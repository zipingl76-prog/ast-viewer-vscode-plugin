package org.example.viewer;

import org.antlr.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 将项目中的 ASTNode 树转换为通用 TreeNode。
 */
public final class AstAdapter {
    private AstAdapter() {}

    public static TreeNode from(ASTNode root) {
        return build(root, new int[]{1});
    }

    private static TreeNode build(ASTNode node, int[] counter) {
        String id = "ast_" + counter[0]++;
        List<TreeNode> children = new ArrayList<>();
        String label = node.getClass().getSimpleName();

        if (node instanceof ProgramNode) {
            ProgramNode p = (ProgramNode) node;
            label = "Program: " + p.name;
            for (ASTNode v : p.varDecl) children.add(build(v, counter));
            for (ASTNode s : p.body) children.add(build(s, counter));
        } else if (node instanceof AssignNode) {
            AssignNode a = (AssignNode) node;
            label = "Assign: " + a.varName + " :=";
            children.add(build(a.expr, counter));
        } else if (node instanceof ReadNode) {
            ReadNode r = (ReadNode) node;
            label = "Read: " + r.varName;
        } else if (node instanceof WriteNode) {
            WriteNode w = (WriteNode) node;
            label = "Write";
            children.add(build(w.expr, counter));
        } else if (node instanceof WhileNode) {
            WhileNode w = (WhileNode) node;
            label = "While";
            children.add(build(w.condition, counter));
            for (ASTNode s : w.body) children.add(build(s, counter));
        } else if (node instanceof IfNode) {
            IfNode i = (IfNode) node;
            label = "If";
            children.add(build(i.condition, counter));
            if (i.thenBlock != null) for (ASTNode s : i.thenBlock) children.add(build(s, counter));
            if (i.elseBlock != null) for (ASTNode s : i.elseBlock) children.add(build(s, counter));
        } else if (node instanceof BinOpNode) {
            BinOpNode b = (BinOpNode) node;
            label = "BinOp: " + b.op;
            children.add(build(b.left, counter));
            children.add(build(b.right, counter));
        } else if (node instanceof VarNode) {
            VarNode v = (VarNode) node;
            label = "Var: " + v.name;
        } else if (node instanceof NumberNode) {
            NumberNode n = (NumberNode) node;
            label = "Number: " + n.value;
        } else if (node instanceof BlockNode) {
            BlockNode b = (BlockNode) node;
            label = "Block";
            if (b.statementList instanceof StatementListNode) {
                for (ASTNode s : ((StatementListNode) b.statementList).statements) children.add(build(s, counter));
            }
        } else if (node instanceof StatementListNode) {
            StatementListNode s = (StatementListNode) node;
            label = "StmtList";
            for (ASTNode c : s.statements) children.add(build(c, counter));
        }

        return new DefaultTreeNode(id, label, children);
    }
}


