package org.example.viewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/** TreeNode 的简单实现。 */
public class DefaultTreeNode implements TreeNode {
    private final String id;
    private final String label;
    private final List<TreeNode> children;
    private final Optional<IntRange> range;

    public DefaultTreeNode(String id, String label, List<TreeNode> children) {
        this(id, label, children, null);
    }

    public DefaultTreeNode(String id, String label, List<TreeNode> children, IntRange range) {
        this.id = id;
        this.label = label;
        this.children = new ArrayList<>(children);
        this.range = Optional.ofNullable(range);
    }

    @Override public String id() { return id; }
    @Override public String label() { return label; }
    @Override public List<TreeNode> children() { return Collections.unmodifiableList(children); }
    @Override public Optional<IntRange> range() { return range; }
}


