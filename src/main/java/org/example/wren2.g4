grammar wren2;

program:'program' ID 'is' declaration block;
declaration:'var' varlist ':''integer'';';
varlist:ID(','ID)* ;////连写
block:'begin' statementList 'end';
statementList:statement(';'statement)*;
statement:read
         |write
         |whileNode
         |ifNode
         |assign
         ;
read:'read'ID;
write:'write'eexpr;
assign: ID ':=' eexpr;
whileNode:'while'eexpr'do'statementList'end' 'while';
ifNode:'if'eexpr'then' statementList('else' statementList)? 'end' 'if';//? 表示整个else部分是可选的
eexpr:NUMBER
    |eexpr op=('*'|'/') eexpr
    |eexpr op=('+'|'-') eexpr
    |eexpr op=('<='|'>='|'>'|'<') eexpr
    |'('eexpr')'
    |ID
    ;
ID:[a-zA-Z_][a-zA-Z_0-9]*;
NUMBER:[0-9]+;
WS: [ \t\r\n]+ -> skip ;//处理空格



