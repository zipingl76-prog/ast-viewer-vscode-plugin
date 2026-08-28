package org.example;
import org.antlr.*;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.antlr.wren2Lexer;
import org.antlr.wren2Parser;
import org.antlr.MyWren2Listener;
import org.antlr.ASTNode;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {
        // 1. 读取输入文件
        CharStream input = CharStreams.fromFileName("src/test/java/test.wren2");
        // 2. 词法分析
        wren2Lexer lexer = new wren2Lexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);

        // 3. 语法分析
        wren2Parser parser = new wren2Parser(tokens);
        ParseTree tree = parser.program(); // 入口规则

        // 4. 遍历语法树
       //ParseTreeWalker walker = new ParseTreeWalker();
        /*MyWren2Listener listener = new MyWren2Listener();
        walker.walk(listener, tree);

        ASTNode root = listener.getAST();*/
        MyWren2Visitor visitor=new MyWren2Visitor();
        ASTNode root=visitor.visit(tree);

        System.out.println("线性");
        System.out.println(root);
        System.out.println("\n树状");
        printASTTree(root, "", true);
        
        System.out.println("\n=== Mermaid 可视化 ===");
        generateMermaid(root);
        
        //printASTIndented(root,0);
    }
   

    public static void printASTTree(ASTNode node, String prefix, boolean isTail) {
        if (node == null) return;
        
        String nodeLabel = getNodeLabel(node);
        System.out.println(prefix + (isTail ? "└── " : "├── ") + nodeLabel);
        
        if (node instanceof ProgramNode) {
            ProgramNode p = (ProgramNode) node;
            // 打印程序信息
            System.out.println(prefix + (isTail ? "    " : "│   ") + "├── name: " + p.name);
            System.out.println(prefix + (isTail ? "    " : "│   ") + "├── vars: " +
                    p.varDecl.stream()
                            .map(Object::toString)
                            .collect(Collectors.joining(", ")));
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── body:");
            // 递归打印语句列表
            for (int i = 0; i < p.body.size(); i++) {
                printASTTree(p.body.get(i), prefix + (isTail ? "    " : "│   ") + "    ", i == p.body.size() - 1);
            }
        } else if (node instanceof AssignNode) {
            AssignNode a = (AssignNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "├── var: " + a.varName);
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── expr:");
            printASTTree(a.expr, prefix + (isTail ? "    " : "│   ") + "    ", true);
        } else if (node instanceof ReadNode) {
            ReadNode r = (ReadNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── var: " + r.varName);
        } else if (node instanceof WriteNode) {
            WriteNode w = (WriteNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── expr:");
            printASTTree(w.expr, prefix + (isTail ? "    " : "│   ") + "    ", true);
        } else if (node instanceof WhileNode) {
            WhileNode w = (WhileNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "├── condition:");
            printASTTree(w.condition, prefix + (isTail ? "    " : "│   ") + "│   ", false);
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── body:");
            for (int i = 0; i < w.body.size(); i++) {
                printASTTree(w.body.get(i), prefix + (isTail ? "    " : "│   ") + "    ", i == w.body.size() - 1);
            }
        } else if (node instanceof IfNode) {
            IfNode i = (IfNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "├── condition:");
            printASTTree(i.condition, prefix + (isTail ? "    " : "│   ") + "│   ", false);
            System.out.println(prefix + (isTail ? "    " : "│   ") + "├── then:");
            for (int j = 0; j < i.thenBlock.size(); j++) {
                printASTTree(i.thenBlock.get(j), prefix + (isTail ? "    " : "│   ") + "│   ", j == i.thenBlock.size() - 1 && i.elseBlock == null);
            }
            if (i.elseBlock != null) {
                System.out.println(prefix + (isTail ? "    " : "│   ") + "└── else:");
                for (int j = 0; j < i.elseBlock.size(); j++) {
                    printASTTree(i.elseBlock.get(j), prefix + (isTail ? "    " : "│   ") + "    ", j == i.elseBlock.size() - 1);
                }
            }
        } else if (node instanceof BinOpNode) {
            BinOpNode b = (BinOpNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "├── op: " + b.op);
            System.out.println(prefix + (isTail ? "    " : "│   ") + "├── left:");
            printASTTree(b.left, prefix + (isTail ? "    " : "│   ") + "│   ", false);
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── right:");
            printASTTree(b.right, prefix + (isTail ? "    " : "│   ") + "    ", true);
        } else if (node instanceof BlockNode) {
            BlockNode b = (BlockNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── statements:");
            ASTNode sl = b.statementList;
            if (sl instanceof StatementListNode) {
                StatementListNode list = (StatementListNode) sl;
                for (int i = 0; i < list.statements.size(); i++) {
                    printASTTree(list.statements.get(i),
                            prefix + (isTail ? "    " : "│   ") + "    ",
                            i == list.statements.size() - 1);
                }
            } else if (sl != null) {
                printASTTree(sl, prefix + (isTail ? "    " : "│   ") + "    ", true);
            }
        } else if (node instanceof StatementListNode) {
            StatementListNode list = (StatementListNode) node;
            for (int i = 0; i < list.statements.size(); i++) {
                printASTTree(list.statements.get(i), prefix, i == list.statements.size() - 1);
            }
        } else if (node instanceof VarNode) {
            VarNode v = (VarNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── name: " + v.name);
        } else if (node instanceof NumberNode) {
            NumberNode n = (NumberNode) node;
            System.out.println(prefix + (isTail ? "    " : "│   ") + "└── value: " + n.value);
        }
            

    }
    

    public static void generateMermaid(ASTNode root) {
        System.out.println("```mermaid");
        System.out.println("graph TD");
        generateMermaidNodes(root, "root", new int[]{1});
        System.out.println("```");
    }
    
    private static void generateMermaidNodes(ASTNode node, String parentId, int[] idCounter) {
        if (node == null) return;
        
        String nodeId = "n" + idCounter[0]++;
        String nodeLabel = getNodeLabel(node);
        String displayLabel = nodeLabel;
        
        // 为不同类型的节点添加详细信息
        if (node instanceof ProgramNode) {
            ProgramNode p = (ProgramNode) node;
            displayLabel = "Program: " + p.name + " " + p.varDecl.stream()
                    .map(Object::toString)
                    .collect(Collectors.joining(", "));
        } else if (node instanceof AssignNode) {
            AssignNode a = (AssignNode) node;
            displayLabel = "Assign: " + a.varName + " :=";
        } else if (node instanceof ReadNode) {
            ReadNode r = (ReadNode) node;
            displayLabel = "Read: " + r.varName;
        } else if (node instanceof WriteNode) {
            displayLabel = "Write";
        } else if (node instanceof WhileNode) {
            displayLabel = "While";
        } else if (node instanceof IfNode) {
            displayLabel = "If";
        } else if (node instanceof BinOpNode) {
            BinOpNode b = (BinOpNode) node;
            displayLabel = "BinOp: " + b.op;
        } else if (node instanceof VarNode) {
            VarNode v = (VarNode) node;
            displayLabel = "Var: " + v.name;
        } else if (node instanceof NumberNode) {
            NumberNode n = (NumberNode) node;
            displayLabel = "Number: " + n.value;
        } else if (node instanceof BlockNode) {
            displayLabel = "BlockNode";
        } else if (node instanceof StatementListNode) {
            displayLabel = "StmtList";
        }
        
        System.out.println("    " + nodeId + "[\"" + displayLabel + "\"]");
        if (!parentId.equals("root")) {
            System.out.println("    " + parentId + " --> " + nodeId);
        }
        
        // 递归处理子节点
        if (node instanceof ProgramNode) {
            ProgramNode p = (ProgramNode) node;
            for (ASTNode child : p.body) {
                generateMermaidNodes(child, nodeId, idCounter);
            }
        } else if (node instanceof AssignNode) {
            AssignNode a = (AssignNode) node;
            generateMermaidNodes(a.expr, nodeId, idCounter);
        } else if (node instanceof WriteNode) {
            WriteNode w = (WriteNode) node;
            generateMermaidNodes(w.expr, nodeId, idCounter);
        } else if (node instanceof WhileNode) {
            WhileNode w = (WhileNode) node;
            generateMermaidNodes(w.condition, nodeId, idCounter);
            for (ASTNode child : w.body) {
                generateMermaidNodes(child, nodeId, idCounter);
            }
        } else if (node instanceof IfNode) {
            IfNode i = (IfNode) node;
            generateMermaidNodes(i.condition, nodeId, idCounter);
            for (ASTNode child : i.thenBlock) {
                generateMermaidNodes(child, nodeId, idCounter);
            }
            if (i.elseBlock != null) {
                for (ASTNode child : i.elseBlock) {
                    generateMermaidNodes(child, nodeId, idCounter);
                }
            }
        } else if (node instanceof BinOpNode) {
            BinOpNode b = (BinOpNode) node;
            generateMermaidNodes(b.left, nodeId, idCounter);
            generateMermaidNodes(b.right, nodeId, idCounter);
        } else if (node instanceof BlockNode) {
            ASTNode sl = ((BlockNode) node).statementList;
            if (sl instanceof StatementListNode) {
                for (ASTNode child : ((StatementListNode) sl).statements) {
                    generateMermaidNodes(child, nodeId, idCounter);
                }
            } else if (sl != null) {
                generateMermaidNodes(sl, nodeId, idCounter);
            }
        } else if (node instanceof StatementListNode) {
            for (ASTNode child : ((StatementListNode) node).statements) {
                generateMermaidNodes(child, nodeId, idCounter);
            }
        }
    }
    
  
   
    
    
    // 获取节点标签
    private static String getNodeLabel(ASTNode node) {
        if (node instanceof ProgramNode) return "Program";
        if (node instanceof AssignNode) return "Assign";
        if (node instanceof ReadNode) return "Read";
        if (node instanceof WriteNode) return "Write";
        if (node instanceof WhileNode) return "While";
        if (node instanceof IfNode) return "If";
        if (node instanceof BinOpNode) return "BinOp";
        if (node instanceof VarNode) return "Var";
        if (node instanceof NumberNode) return "Number";
        return node.getClass().getSimpleName();
    }

   public static void printASTIndented(ASTNode node, int indent) {
       if (node == null) return;
       String pad = " ".repeat(indent);

       if (node instanceof ProgramNode) {
           ProgramNode p = (ProgramNode) node;
           System.out.println(pad + "ProgramNode: " + p.name + " vars: " + p.varDecl.stream()
                   .map(Object::toString)
                   .collect(Collectors.joining(", ")));
           for (ASTNode stmt : p.body) {
               printASTIndented(stmt, indent + 2);
           }
       } else if (node instanceof AssignNode) {
           AssignNode a = (AssignNode) node;
           System.out.println(pad + "AssignNode: " + a.varName + " := ");
           printASTIndented(a.expr, indent + 2);
       } else if (node instanceof ReadNode) {
           ReadNode r = (ReadNode) node;
           System.out.println(pad + "ReadNode: " + r.varName);
       } else if (node instanceof WriteNode) {
           WriteNode w = (WriteNode) node;
           System.out.println(pad + "WriteNode:");
           printASTIndented(w.expr, indent + 2);
       } else if (node instanceof WhileNode) {
           WhileNode w = (WhileNode) node;
           System.out.println(pad + "WhileNode: ");
           System.out.println(pad + "  Condition:");
           printASTIndented(w.condition, indent + 4);
           System.out.println(pad + "  Body:");
           for (ASTNode stmt : w.body) {
               printASTIndented(stmt, indent + 4);
           }
       } else if (node instanceof IfNode) {
           IfNode i = (IfNode) node;
           System.out.println(pad + "IfNode: ");
           System.out.println(pad + "  Condition:");
           printASTIndented(i.condition, indent + 4);
           System.out.println(pad + "  Then:");
           for (ASTNode stmt : i.thenBlock) {
               printASTIndented(stmt, indent + 4);
           }
           if (i.elseBlock != null) {
               System.out.println(pad + "  Else:");
               for (ASTNode stmt : i.elseBlock) {
                   printASTIndented(stmt, indent + 4);
               }
           }
       } else if (node instanceof BinOpNode) {
           BinOpNode b = (BinOpNode) node;
           System.out.println(pad + "BinOpNode: " + b.op);
           printASTIndented(b.left, indent + 2);
           printASTIndented(b.right, indent + 2);
       } else if (node instanceof VarNode) {
           VarNode v = (VarNode) node;
           System.out.println(pad + "VarNode: " + v.name);
       } else if (node instanceof NumberNode) {
           NumberNode n = (NumberNode) node;
           System.out.println(pad + "NumberNode: " + n.value);
       }
   }

}
