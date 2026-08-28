package org.example.viewer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** 将通用 TreeNode 导出为 Mermaid 文本。 */
public final class MermaidExporter {
    private MermaidExporter() {}

    public static String export(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        sb.append("graph TD\n");
        List<String> lines = new ArrayList<>();
        emit(root, "", new int[]{1}, lines);
        for (String l : lines) sb.append("    ").append(l).append('\n');
        return sb.toString();
    }

    private static void emit(TreeNode node, String parentId, int[] counter, List<String> out) {
        String id = "n" + counter[0]++;
        String label = node.label().replace("\"", "' ");
        out.add(id + "[\"" + label + "\"]");
        if (!parentId.isEmpty()) out.add(parentId + " --> " + id);
        for (TreeNode c : node.children()) emit(c, id, counter, out);
    }
}


