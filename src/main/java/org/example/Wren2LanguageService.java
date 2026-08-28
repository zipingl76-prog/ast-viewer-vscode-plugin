package org.example;

import org.antlr.ASTNode;
import org.antlr.MyWren2Visitor;
import org.antlr.wren2Lexer;
import org.antlr.wren2Parser;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.RecognitionException;
import org.example.viewer.AstAdapter;
import org.example.viewer.TreeNode;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class Wren2LanguageService {
    private Wren2LanguageService() {}

    public static void main(String[] args) throws Exception {
        StringBuilder source = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) source.append(line).append('\n');
        }
        try {
            System.out.println(parse(source.toString()));
        } catch (Exception error) {
            System.out.println("{\"ok\":false,\"error\":" + quote(error.getMessage()) + "}");
        }
    }

    public static String parse(String source) {
        wren2Lexer lexer = new wren2Lexer(CharStreams.fromString(source));
        wren2Parser parser = new wren2Parser(new CommonTokenStream(lexer));
        SyntaxErrorListener errors = new SyntaxErrorListener();
        lexer.removeErrorListeners();
        parser.removeErrorListeners();
        lexer.addErrorListener(errors);
        parser.addErrorListener(errors);
        ASTNode ast = new MyWren2Visitor().visit(parser.program());
        if (errors.message != null) return "{\"ok\":false,\"error\":" + quote(errors.message) + "}";
        return "{\"ok\":true,\"tree\":" + nodeJson(AstAdapter.from(ast)) + "}";
    }

    private static String nodeJson(TreeNode node) {
        StringBuilder json = new StringBuilder("{\"id\":");
        json.append(quote(node.id())).append(",\"label\":").append(quote(node.label())).append(",\"children\":[");
        List<TreeNode> children = node.children();
        for (int i = 0; i < children.size(); i++) {
            if (i > 0) json.append(',');
            json.append(nodeJson(children.get(i)));
        }
        return json.append("]}").toString();
    }

    private static String quote(String value) {
        if (value == null) return "\"Unknown parser error\"";
        return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\r", "\\r").replace("\n", "\\n") + "\"";
    }

    private static final class SyntaxErrorListener extends BaseErrorListener {
        private String message;

        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line,
                                int charPositionInLine, String msg, RecognitionException exception) {
            if (message == null) message = "line " + line + ":" + (charPositionInLine + 1) + " " + msg;
        }
    }
}