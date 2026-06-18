
import java_cup.runtime.Symbol;

%%
%public
%class Lexer
%unicode
%cup
%line
%column

%{
  private Symbol symbol(int type) {
    return new Symbol(type, yyline, yycolumn);
  }
  private Symbol symbol(int type, Object value) {
    return new Symbol(type, yyline, yycolumn, value);
  }
%}

WHITESPACE = [ \t\r\n]+
ID         = [A-Za-z_][A-Za-z0-9_]*
NUMBER     = [0-9]+
STRING     = \"([^\"\\]|\\.)*\"
VARREF     = \$[A-Za-z_][A-Za-z0-9_]*

%%

{WHITESPACE}       { /* skip */ }
"//".*             { /* skip line comments */ }

"config"           { return symbol(sym.CONFIG); }
"let"              { return symbol(sym.LET); }
"test"             { return symbol(sym.TEST); }
"GET"              { return symbol(sym.GET); }
"POST"             { return symbol(sym.POST); }
"PUT"              { return symbol(sym.PUT); }
"DELETE"           { return symbol(sym.DELETE); }
"header"           { return symbol(sym.HEADER); }
"body"             { return symbol(sym.BODY); }
"expect"           { return symbol(sym.EXPECT); }
"status"           { return symbol(sym.STATUS); }
"base_url"         { return symbol(sym.BASE_URL); }
"contains"         { return symbol(sym.CONTAINS); }

"{"                { return symbol(sym.LBRACE); }
"}"                { return symbol(sym.RBRACE); }
";"                { return symbol(sym.SEMI); }
"="                { return symbol(sym.EQ); }

{NUMBER}            { return symbol(sym.NUMBER, Integer.valueOf(yytext())); }
{STRING}            { String s = yytext().substring(1, yytext().length()-1); return symbol(sym.STRING, s); }
{VARREF}            { return symbol(sym.VARREF, yytext().substring(1)); }
{ID}                { return symbol(sym.IDENTIFIER, yytext()); }

.                    { /* ignore unknown characters */ }
