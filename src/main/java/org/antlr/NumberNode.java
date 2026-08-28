package org.antlr;

public class NumberNode extends ASTNode {
    public String value;
    public NumberNode(String value) { this.value = value; }
    public String toString(){
        return value;
    }

}