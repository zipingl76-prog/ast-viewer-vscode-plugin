package org.antlr;

public class WriteNode extends ASTNode{
    public ASTNode expr;
    public WriteNode(ASTNode expr) { this.expr = expr; }
    public String toString() {
        return " Write "+expr;
    }
}
