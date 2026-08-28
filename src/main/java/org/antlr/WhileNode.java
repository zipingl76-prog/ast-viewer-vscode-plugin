package org.antlr;

import java.util.stream.Collectors;

public class WhileNode extends ASTNode{
    public ASTNode condition;
    public java.util.List<ASTNode> body;

    public WhileNode(ASTNode condition, java.util.List<ASTNode> body) {
        this.condition = condition;
        this.body = body;
    }
    public String toString(){

        String bodyStr = body.stream().map(Object::toString).collect(Collectors.joining(" "));
        return "while (" + condition + " " + bodyStr+")";
    }
}
