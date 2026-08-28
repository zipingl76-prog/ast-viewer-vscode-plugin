const vscode = require('vscode');
const cp = require('child_process');
const fs = require('fs');
const os = require('os');
const path = require('path');

let panel;
let extensionRoot;
let lastSource = '';

function activate(context) {
  extensionRoot = context.extensionPath;
  context.subscriptions.push(
    vscode.commands.registerCommand('wren2.openAst', () => openAst(context)),
    vscode.commands.registerCommand('wren2.refreshAst', refresh),
  );
}

function openAst(context) {
  const activeDocument = vscode.window.activeTextEditor && vscode.window.activeTextEditor.document;
  if (activeDocument && activeDocument.languageId === 'wren2') {
    lastSource = activeDocument.getText();
  }
  if (!panel) {
    panel = vscode.window.createWebviewPanel('wren2Ast', 'Wren2 AST Parser', vscode.ViewColumn.Beside, { enableScripts: true });
    panel.webview.html = fs.readFileSync(path.join(context.extensionPath, 'media', 'ast.html'), 'utf8');
    panel.onDidDispose(() => { panel = undefined; });
    panel.webview.onDidReceiveMessage(message => {
      if (message.type === 'ready') panel.webview.postMessage({ type: 'init', source: lastSource });
      if (message.type === 'parse') parseSource(message.source || '');
    });
  } else {
    panel.reveal(vscode.ViewColumn.Beside);
    panel.webview.postMessage({ type: 'init', source: lastSource });
  }
}

function refresh() {
  parseSource(lastSource);
}

function parseSource(source) {
  if (!panel) return;
  lastSource = source;
  if (!source.trim()) {
    return panel.webview.postMessage({ type: 'error', message: '请输入 Wren2 代码后再解析。' });
  }
  const config = vscode.workspace.getConfiguration('wren2');
  const classpath = resolveClasspath(config.get('classpath'));
  if (!classpath) return panel.webview.postMessage({ type: 'error', message: 'Could not find Wren2 parser classpath.' });
  const result = cp.spawnSync(config.get('javaCommand'), ['-cp', classpath, 'org.example.Wren2LanguageService'], {
    input: source, encoding: 'utf8', maxBuffer: 4 * 1024 * 1024
  });
  if (result.error) return panel.webview.postMessage({ type: 'error', message: result.error.message });
  try { panel.webview.postMessage(JSON.parse(result.stdout)); }
  catch (_) { panel.webview.postMessage({ type: 'error', message: result.stderr || 'Parser returned invalid JSON.' }); }
}

function resolveClasspath(configured) {
  if (configured) return configured;
  const mavenRuntime = path.join(os.homedir(), '.m2', 'repository', 'org', 'antlr', 'antlr4-runtime', '4.13.2', 'antlr4-runtime-4.13.2.jar');
  const bundledRuntime = extensionRoot && path.join(extensionRoot, 'server', 'antlr4-runtime-4.13.2.jar');
  const bundledBridge = extensionRoot && path.join(extensionRoot, 'server', 'wren2-1.0-SNAPSHOT.jar');
  let directory = vscode.workspace.workspaceFolders && vscode.workspace.workspaceFolders[0].uri.fsPath;
  while (directory) {
    const classes = path.join(directory, 'target', 'classes');
    if (fs.existsSync(classes) && fs.existsSync(mavenRuntime)) return [classes, mavenRuntime].join(path.delimiter);
    if (fs.existsSync(classes) && bundledRuntime && fs.existsSync(bundledRuntime)) return [classes, bundledRuntime].join(path.delimiter);
    const parent = path.dirname(directory);
    if (parent === directory) break;
    directory = parent;
  }
  if (bundledBridge && bundledRuntime && fs.existsSync(bundledBridge) && fs.existsSync(bundledRuntime)) {
    return [bundledBridge, bundledRuntime].join(path.delimiter);
  }
  return '';
}

function deactivate() {}
module.exports = { activate, deactivate };
