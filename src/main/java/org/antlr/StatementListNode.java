package org.antlr;
import java.util.List;
public class StatementListNode extends ASTNode{
    public List<ASTNode> statements;

    public StatementListNode(List<ASTNode> statements) {
        this.statements = statements;
    }

    @Override
    public String toString() {
        return String.join("; ", statements.stream()
                .map(Object::toString)
                .toArray(String[]::new));
    }
}
