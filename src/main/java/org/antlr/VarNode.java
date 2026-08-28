package org.antlr;

public class VarNode extends ASTNode{
        public String name;
        public VarNode(String name) { this.name = name; }
        public String toString(){
            return name;
        }

}
