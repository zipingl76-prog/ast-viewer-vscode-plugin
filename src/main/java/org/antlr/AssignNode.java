package org.antlr;

public class AssignNode extends ASTNode {
    public String varName;
    public ASTNode expr;
    public AssignNode(String varName, ASTNode expr) {
        this.varName = varName;
        this.expr = expr;
    }
    public String toString(){
        return ":="+varName+expr;
    }
}
