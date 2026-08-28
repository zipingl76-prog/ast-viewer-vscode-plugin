// Generated from D:/idea project/wren2/src/main/java/org/example/wren2.g4 by ANTLR 4.13.2
package org.antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link wren2Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface wren2Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link wren2Parser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(wren2Parser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(wren2Parser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#varlist}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarlist(wren2Parser.VarlistContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(wren2Parser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#statementList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatementList(wren2Parser.StatementListContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(wren2Parser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#read}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRead(wren2Parser.ReadContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#write}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWrite(wren2Parser.WriteContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#assign}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssign(wren2Parser.AssignContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#whileNode}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileNode(wren2Parser.WhileNodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#ifNode}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfNode(wren2Parser.IfNodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link wren2Parser#eexpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEexpr(wren2Parser.EexprContext ctx);
}