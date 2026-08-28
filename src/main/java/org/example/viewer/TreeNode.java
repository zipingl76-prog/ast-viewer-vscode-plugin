package org.example.viewer;

import java.util.List;
import java.util.Optional;

/**
 * 通用树节点模型，既可承载 ANTLR 的 ST，也可承载自定义 AST。
 */
public interface TreeNode {
    String id();
    String label();
    List<TreeNode> children();

    /** 源码区间（可选），用于 IDE 高亮联动。 */
    default Optional<IntRange> range() { return Optional.empty(); }

    /** 简单整数区间。 */
    final class IntRange {
        public final int start;
        public final int end;
        public IntRange(int start, int end) { this.start = start; this.end = end; }
    }
}


