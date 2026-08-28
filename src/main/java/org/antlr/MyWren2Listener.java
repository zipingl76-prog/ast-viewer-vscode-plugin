package org.antlr;
import java.util.*;

public class MyWren2Listener extends wren2BaseListener {
    public Stack<ASTNode> stack = new Stack<>();
    public List<ASTNode> varDecl = new ArrayList<>();
    public String programName;
    public ASTNode root;
    //prog
    @Override
    public void exitProgram(wren2Parser.ProgramContext ctx) {
        // program: 'program' ID 'is' declaration block;
        programName = ctx.ID().getText();

        System.out.println("exitProgram called!");
        ASTNode body = stack.pop(); // BlockNode
        // 变量声明已在 exitDeclaration 处理
        root = new ProgramNode(programName, varDecl, ((BlockNode)body).stmts);
        System.out.println("root = " + root);
    }

    
    // 2. 变量声明
    @Override
    public void exitDeclaration(wren2Parser.DeclarationContext ctx) {
        // declaration: 'var' varlist ':' 'integer' ';';
        String varListText = ctx.varlist().getText();
        String[] vars = varListText.split(" ");
        for (String v : vars) varDecl.add(new VarNode(v.trim()));//去掉前后空格
    }

    // 3. 语句块
    @Override
    public void exitBlock(wren2Parser.BlockContext ctx) {
        // block: 'begin' statementList 'end';
        List<ASTNode> stmts = ((StmtListNode)stack.pop()).stmts;
        stack.push(new BlockNode(stmts));
    }

    // 4. 语句列表
    @Override
    public void exitStatementList(wren2Parser.StatementListContext ctx) {
        List<ASTNode> stmts = new ArrayList<>();
        for (int i = 0; i < ctx.statement().size(); i++) {
            stmts.add(stack.pop());
        }
        Collections.reverse(stmts);
        stack.push(new StmtListNode(stmts));
    }

    // 5. 赋值
    @Override
    public void exitAssign(wren2Parser.AssignContext ctx) {
        ASTNode expr = stack.pop();
        String varName = ctx.ID().getText();
        stack.push(new AssignNode(varName, expr));
    }

    // 6. 读
    @Override
    public void exitRead(wren2Parser.ReadContext ctx) {
        stack.push(new ReadNode(ctx.ID().getText()));
    }

    // 7. 写
    @Override
    public void exitWrite(wren2Parser.WriteContext ctx) {
        ASTNode expr = stack.pop();
        stack.push(new WriteNode(expr));
    }

    // 8. while
    @Override
    public void exitWhileNode(wren2Parser.WhileNodeContext ctx) {
        List<ASTNode> body = ((StmtListNode)stack.pop()).stmts;
        ASTNode cond = stack.pop();
        stack.push(new WhileNode(cond, body));
    }

    // 9. if
    @Override
    public void exitIfNode(wren2Parser.IfNodeContext ctx) {
        List<ASTNode> elseBlock = null;
        if (ctx.statementList().size() == 2) {
            elseBlock = ((StmtListNode)stack.pop()).stmts;
        }
        List<ASTNode> thenBlock = ((StmtListNode)stack.pop()).stmts;
        ASTNode cond = stack.pop();
        stack.push(new IfNode(cond, thenBlock, elseBlock));
    }

    // 10. 表达式
    @Override
    public void exitEexpr(wren2Parser.EexprContext ctx) {
        if (ctx.NUMBER() != null) {
            stack.push(new NumberNode(ctx.NUMBER().getText()));
        } else if (ctx.ID() != null) {
            stack.push(new VarNode(ctx.ID().getText()));
        } else if (ctx.op != null) {
            ASTNode right = stack.pop();
            ASTNode left = stack.pop();
            stack.push(new BinOpNode(ctx.op.getText(), left, right));
        } else if (ctx.eexpr().size() == 1) {
            stack.push(stack.pop());
        }
    }

    
    public ASTNode getAST() {
        return root;
    }

    // 一个代码块中有多条语句时使用stmts
    static class StmtListNode extends ASTNode {
        public List<ASTNode> stmts;
        public StmtListNode(List<ASTNode> stmts) { this.stmts = stmts; }
    }
    static class BlockNode extends ASTNode {
        public List<ASTNode> stmts;
        public BlockNode(List<ASTNode> stmts) { this.stmts = stmts; }
    }
}