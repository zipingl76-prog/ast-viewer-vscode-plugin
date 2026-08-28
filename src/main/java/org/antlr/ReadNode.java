package org.antlr;

public class ReadNode extends ASTNode{
    public String varName;
    public ReadNode(String varName) { this.varName = varName; }
    public String toString(){
        return " Read "+varName;
    }
}
