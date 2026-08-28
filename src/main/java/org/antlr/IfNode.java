package org.antlr;

public class IfNode extends ASTNode{
    public ASTNode condition;
    public java.util.List<ASTNode> thenBlock;
    public java.util.List<ASTNode> elseBlock; // 可为null

    public IfNode(ASTNode condition, java.util.List<ASTNode> thenBlock, java.util.List<ASTNode> elseBlock) {
        this.condition = condition;
        this.thenBlock = thenBlock;
        this.elseBlock = elseBlock;
    }
    public String toString(){
        return "if("+condition+"then"+thenBlock+"else"+elseBlock+")";
    }
}
