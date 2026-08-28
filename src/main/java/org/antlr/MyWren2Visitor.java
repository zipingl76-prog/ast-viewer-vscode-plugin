package org.antlr;

import java.util.List;
import java.util.ArrayList;

public class MyWren2Visitor extends wren2BaseVisitor<ASTNode> {

    @Override
    public ASTNode visitProgram(wren2Parser.ProgramContext ctx) {
        // 获取程序名
        String programName = ctx.ID().getText();

        List<ASTNode> declarations = new ArrayList<>();
        declarations.add(visit(ctx.declaration()));

        List<ASTNode> bodyStatements = new ArrayList<>();
        bodyStatements.add(visit(ctx.block()));

        // 创建ProgramNode
        return new ProgramNode(programName, declarations,bodyStatements);
    }

    @Override
    public ASTNode visitDeclaration(wren2Parser.DeclarationContext ctx) {
        // 解析变量列表
        String varListText = ctx.varlist().getText();
        String[] vars = varListText.split(",");

        // 创建DeclarationNode（需要先定义这个类）
        return new DeclarationNode(vars);
    }

    @Override
    public ASTNode visitBlock(wren2Parser.BlockContext ctx) {
        // 访问语句列表
        ASTNode statementList = visit(ctx.statementList());
        return new BlockNode(statementList);
    }

    @Override
    public ASTNode visitStatementList(wren2Parser.StatementListContext ctx) {
        // 处理多个语句
        List<ASTNode> statements = new ArrayList<>();
        for (wren2Parser.StatementContext stmtCtx : ctx.statement()) {
            ASTNode stmt = visit(stmtCtx);
            if (stmt != null) {
                statements.add(stmt);
            }
        }
        return new StatementListNode(statements);
    }

    @Override
    public ASTNode visitStatement(wren2Parser.StatementContext ctx) {
        // 根据语句类型分发到相应的访问方法
        if (ctx.read() != null) {
            return visit(ctx.read());
        } else if (ctx.write() != null) {
            return visit(ctx.write());
        } else if (ctx.whileNode() != null) {
            return visit(ctx.whileNode());
        } else if (ctx.ifNode() != null) {
            return visit(ctx.ifNode());
        } else if (ctx.assign() != null) {
            return visit(ctx.assign());
        }
        return null;
    }

    @Override
    public ASTNode visitAssign(wren2Parser.AssignContext ctx) {
        String varName = ctx.ID().getText();
        ASTNode expr = visit(ctx.eexpr());
        return new AssignNode(varName, expr);
    }

    @Override
    public ASTNode visitRead(wren2Parser.ReadContext ctx) {
        String varName = ctx.ID().getText();
        return new ReadNode(varName);
    }

    @Override
    public ASTNode visitWrite(wren2Parser.WriteContext ctx) {
        ASTNode expr = visit(ctx.eexpr());
        return new WriteNode(expr);
    }

    @Override
    public ASTNode visitWhileNode(wren2Parser.WhileNodeContext ctx) {
        ASTNode condition = visit(ctx.eexpr());
        //ASTNode body = visit(ctx.statementList());
        List<ASTNode> body = new ArrayList<>();
        body.add(visit(ctx.statementList()));
        return new WhileNode(condition, body);
    }

    @Override
    public ASTNode visitIfNode(wren2Parser.IfNodeContext ctx) {
        ASTNode condition = visit(ctx.eexpr());
        //ASTNode thenBody = visit(ctx.statementList(0));
       // ASTNode elseBody = null;
        List<ASTNode>thenBody = new ArrayList<>();
        thenBody.add(visit(ctx.statementList(0)));
        // 如果有else部分
        List<ASTNode>elseBody=new ArrayList<>();
        if (ctx.statementList().size() > 1) {
            elseBody.add(visit(ctx.statementList(1)));
        }

        return new IfNode(condition, thenBody, elseBody);
    }

    @Override
    public ASTNode visitEexpr(wren2Parser.EexprContext ctx) {
        // 处理表达式
        if (ctx.NUMBER() != null) {
           // return new NumberNode(Integer.parseInt(ctx.NUMBER().getText()));
            return new NumberNode(ctx.NUMBER().getText());
        }

        if (ctx.ID() != null) {
            return new VarNode(ctx.ID().getText());
        }

        if (ctx.eexpr().size() == 2) {
            // 二元运算
            ASTNode left = visit(ctx.eexpr(0));
            ASTNode right = visit(ctx.eexpr(1));
            String op = ctx.op.getText();
            return new BinOpNode(op, left, right);
        }

        if (ctx.eexpr().size() == 1) {
            // 括号表达式
            return visit(ctx.eexpr(0));
        }

        return null;
    }
}