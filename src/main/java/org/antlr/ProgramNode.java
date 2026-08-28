package org.antlr;

import java.util.stream.Collectors;

public class ProgramNode extends ASTNode{
    public String name;
    public java.util.List<ASTNode> varDecl;
    public java.util.List<ASTNode> body;

    public ProgramNode(String name, java.util.List<ASTNode> varDecl, java.util.List<ASTNode> body) {
        this.name = name;
        this.varDecl = varDecl;
        this.body = body;
    }
    public String toString() {
        String vars = varDecl.stream()
                .map(Object::toString)           // 将每个ASTNode转换为String
                .collect(Collectors.joining(" ")); // 用空格连接所有String
        String bodys = body.stream().map(Object::toString).collect(Collectors.joining(" "));
        return  name+" "+ vars+" " + bodys;
    }
}
