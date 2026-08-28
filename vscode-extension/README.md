# Wren2 AST Viewer Extension

This folder contains the VS Code extension frontend for the Wren2 AST Viewer project.

For full project documentation, installation instructions, development setup, architecture notes, and troubleshooting, see the repository-level `README.md`.

## Quick Start

```powershell
npm install
npm run package
code --install-extension wren2-ast-viewer-0.2.1.vsix --force
```

Then reload VS Code and run:

```text
Wren2: Open AST Viewer
```

The extension opens a Webview where you can enter Wren2 source code, click **Parse**, and inspect the generated AST graph.
