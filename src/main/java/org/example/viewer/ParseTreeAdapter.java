package org.example.viewer;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;

/**
 * 将 ANTLR ParseTree 转为通用 TreeNode。
 */
public final class ParseTreeAdapter {
    private ParseTreeAdapter() {}

    public static TreeNode from(ParseTree root) {
        return build(root, new int[]{1});
    }

    private static TreeNode build(ParseTree node, int[] counter) {
        String id = "st_" + counter[0]++;
        List<TreeNode> children = new ArrayList<>();

        String label;
        TreeNode.IntRange range = null;

        if (node instanceof TerminalNode) {
            Token t = ((TerminalNode) node).getSymbol();
            label = t.getText();
            if (t != null) range = new TreeNode.IntRange(t.getStartIndex(), t.getStopIndex());
        } else if (node instanceof RuleNode) {
            ParserRuleContext ctx = (ParserRuleContext) ((RuleNode) node).getRuleContext();
            label = ctx.getClass().getSimpleName().replace("Context", "");
            for (int i = 0; i < node.getChildCount(); i++) {
                children.add(build(node.getChild(i), counter));
            }
            if (ctx.getStart() != null && ctx.getStop() != null) {
                range = new TreeNode.IntRange(ctx.getStart().getStartIndex(), ctx.getStop().getStopIndex());
            }
        } else {
            label = node.getClass().getSimpleName();
        }

        return new DefaultTreeNode(id, label, children, range);
    }
}


