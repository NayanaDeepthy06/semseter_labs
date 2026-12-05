
%{
#include <stdio.h>
int words = 0;
%}

%%
[ \t\n]+       ;
[a-zA-Z0-9]+   { words++; }
.              ;
%%

int yywrap()
{
    return 1;
}

int main()
{
    printf("Enter text:\n");
    yylex();
    printf("Total Words = %d\n", words);
    return 0;
}
