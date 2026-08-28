package org.antlr;

public class BinOpNode extends ASTNode{
    public String op;
    public ASTNode left, right;

    public BinOpNode(String op, ASTNode left, ASTNode right) {
        this.op = op;
        this.left = left;
        this.right = right;
    }

    public String toString() {
        return  op +left + right;
    }
}
