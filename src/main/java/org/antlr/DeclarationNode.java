package org.antlr;

public class DeclarationNode extends ASTNode{
    public String[] variables;

    public DeclarationNode(String[] variables) {
        this.variables = variables;
    }

    @Override
    public String toString() {
        return "var " + String.join(", ", variables) + " : integer";
    }
}
