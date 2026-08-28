# Wren2 AST Viewer

Wren2 AST Viewer is a VS Code extension and Java parser project for a small Wren2-like language. It parses source code with ANTLR4 and displays the generated Abstract Syntax Tree as an interactive SVG graph.

The current frontend is a VS Code Webview. Users can type or paste Wren2 code, click **Parse**, and inspect the AST directly inside VS Code.

## Quick Start

### 1. Install The Extension

```powershell
code --install-extension vscode-extension/wren2-ast-viewer-0.2.1.vsix --force
```

If the command is not available after installation, press `Ctrl+Shift+P`, search for `Reload Window`, and run **Developer: Reload Window**.

### 2. Open The AST Viewer

In VS Code, press `Ctrl+Shift+P` and run:

```text
Wren2: Open AST Viewer
```

### 3. Parse Wren2 Code

Paste or type code into the left editor, then click **Parse**. The AST graph appears on the right.

Use **Fit** for a readable view, **Overview** for the full tree, the mouse wheel to zoom, drag to pan, and node clicks to view details.

## Example

```wren2
program binary is
var n,p : integer ;
begin
read n; p := 2;
while p<=n do p := 2*p end while ;
p := p/2;
while p>0 do
if n>= p then write 1; n := n-p else write 0 end if ;
p := p/2
end while
end
```

## Development

### Build the Java backend

```powershell
mvn clean package -DskipTests
```

This creates `target/wren2-1.0-SNAPSHOT.jar`.

### Build the VS Code extension

```powershell
cd vscode-extension
npm install
npm run package
```

This creates `vscode-extension/wren2-ast-viewer-0.2.1.vsix`. Install it with:

```powershell
code --install-extension wren2-ast-viewer-0.2.1.vsix --force
```

## Requirements

- Visual Studio Code 1.85.0 or newer
- Java 11 or newer
- Maven
- Node.js and npm

For packaged VSIX users, Java must still be available through the `java` command.

## Features

- ANTLR4 lexer and parser for a Wren2 language subset.
- Java visitor that builds custom AST nodes.
- VS Code Webview frontend.
- Source-code input area inside the extension.
- One-click parsing.
- Interactive SVG AST graph.
- Zoom, pan, fit, and overview controls.
- Clickable AST node details.
- Parser error messages in the UI.
- Bundled parser jar and ANTLR runtime for easier installation.

## Supported Syntax

- `program <name> is ...`
- `var` integer declarations
- `begin ... end` blocks
- `read` and `write`
- assignments with `:=`
- `while ... do ... end while`
- `if ... then ... else ... end if`
- arithmetic operators: `+`, `-`, `*`, `/`
- comparison operators: `<`, `>`, `<=`, `>=`
- identifiers and integer literals

## Project Structure

```text
.
+-- pom.xml
+-- src/main/java/org/antlr/
|   +-- AST node classes
|   +-- MyWren2Visitor.java
|   +-- generated ANTLR files
+-- src/main/java/org/example/
|   +-- wren2.g4
|   +-- Wren2LanguageService.java
|   +-- viewer/
+-- vscode-extension/
    +-- extension.js
    +-- media/ast.html
    +-- server/
    +-- package.json
```

## Architecture

The extension sends source code from the Webview to `extension.js`. The extension runs `Wren2LanguageService`, which reads source code from standard input, parses it with ANTLR4, converts the AST to JSON, and sends the result back to the Webview for rendering.

The old Java Swing visualizer has been removed. The frontend is now implemented as a VS Code Webview extension.

## Troubleshooting

If the command does not appear, make sure the extension is installed, then reload VS Code:

```powershell
code --list-extensions --show-versions | Select-String wren2
```

If parsing fails because Java is missing:

```powershell
java -version
```

If needed, configure `wren2.javaCommand` in VS Code settings. No license has been added yet.
