package org.example.plugin;

import org.antlr.ASTNode;
import org.antlr.MyWren2Visitor;
import org.antlr.wren2Lexer;
import org.antlr.wren2Parser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Minimal Maven goal that parses a Wren2 program and dumps the produced AST to disk.
 */
@Mojo(name = "generate-ast", defaultPhase = LifecyclePhase.GENERATE_SOURCES, threadSafe = true)
public class Wren2Mojo extends AbstractMojo {

    /**
     * Location of the Wren2 source file to parse.
     */
    @Parameter(property = "wren2.sourceFile", required = true)
    private File sourceFile;

    /**
     * Output file that will hold the textual representation of the AST.
     */
    @Parameter(property = "wren2.outputFile",
               defaultValue = "${project.build.directory}/wren2/ast.txt")
    private File outputFile;

    @Override
    public void execute() throws MojoExecutionException {
        validateInput();
        getLog().info("Parsing Wren2 source: " + sourceFile.getAbsolutePath());

        try {
            ASTNode ast = buildAst(sourceFile.toPath());
            writeAst(ast);
        } catch (IOException e) {
            throw new MojoExecutionException("Failed to parse source file", e);
        }
    }

    private void validateInput() throws MojoExecutionException {
        if (sourceFile == null) {
            throw new MojoExecutionException("Parameter 'sourceFile' must be provided");
        }
        if (!sourceFile.isFile()) {
            throw new MojoExecutionException(
                    "Parameter 'sourceFile' must point to an existing file: " + sourceFile);
        }
    }

    private ASTNode buildAst(Path sourcePath) throws IOException {
        CharStream input = CharStreams.fromPath(sourcePath);
        wren2Lexer lexer = new wren2Lexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        wren2Parser parser = new wren2Parser(tokens);
        return new MyWren2Visitor().visitProgram(parser.program());
    }

    private void writeAst(ASTNode ast) throws IOException {
        if (ast == null) {
            getLog().warn("No AST was produced for the provided source file");
            return;
        }

        Path outputPath = outputFile.toPath();
        Path parent = outputPath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(outputPath, ast + System.lineSeparator());
        getLog().info("Wrote AST to " + outputPath.toAbsolutePath());
    }
}

