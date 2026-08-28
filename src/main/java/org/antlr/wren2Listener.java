// Generated from D:/idea project/wren2/src/main/java/org/example/wren2.g4 by ANTLR 4.13.2
package org.antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link wren2Parser}.
 */
public interface wren2Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link wren2Parser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(wren2Parser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(wren2Parser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(wren2Parser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(wren2Parser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#varlist}.
	 * @param ctx the parse tree
	 */
	void enterVarlist(wren2Parser.VarlistContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#varlist}.
	 * @param ctx the parse tree
	 */
	void exitVarlist(wren2Parser.VarlistContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(wren2Parser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(wren2Parser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#statementList}.
	 * @param ctx the parse tree
	 */
	void enterStatementList(wren2Parser.StatementListContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#statementList}.
	 * @param ctx the parse tree
	 */
	void exitStatementList(wren2Parser.StatementListContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(wren2Parser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(wren2Parser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#read}.
	 * @param ctx the parse tree
	 */
	void enterRead(wren2Parser.ReadContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#read}.
	 * @param ctx the parse tree
	 */
	void exitRead(wren2Parser.ReadContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#write}.
	 * @param ctx the parse tree
	 */
	void enterWrite(wren2Parser.WriteContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#write}.
	 * @param ctx the parse tree
	 */
	void exitWrite(wren2Parser.WriteContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#assign}.
	 * @param ctx the parse tree
	 */
	void enterAssign(wren2Parser.AssignContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#assign}.
	 * @param ctx the parse tree
	 */
	void exitAssign(wren2Parser.AssignContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#whileNode}.
	 * @param ctx the parse tree
	 */
	void enterWhileNode(wren2Parser.WhileNodeContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#whileNode}.
	 * @param ctx the parse tree
	 */
	void exitWhileNode(wren2Parser.WhileNodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#ifNode}.
	 * @param ctx the parse tree
	 */
	void enterIfNode(wren2Parser.IfNodeContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#ifNode}.
	 * @param ctx the parse tree
	 */
	void exitIfNode(wren2Parser.IfNodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link wren2Parser#eexpr}.
	 * @param ctx the parse tree
	 */
	void enterEexpr(wren2Parser.EexprContext ctx);
	/**
	 * Exit a parse tree produced by {@link wren2Parser#eexpr}.
	 * @param ctx the parse tree
	 */
	void exitEexpr(wren2Parser.EexprContext ctx);
}