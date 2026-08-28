package org.antlr;

public class BlockNode extends ASTNode {
    public ASTNode statementList;

    public BlockNode(ASTNode statementList) {
        this.statementList = statementList;
    }

    @Override
    public String toString() {
        return "begin " + statementList + " end";
    }
}