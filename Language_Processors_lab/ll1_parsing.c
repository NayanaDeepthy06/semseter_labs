//To write a C program to generate the LL(1) parsing table for the expression grammar.
#include <stdio.h>

int main()
{
    printf("\nLL(1) Parsing Table\n\n");

    printf("Non-Terminal\t i\t +\t *\t (\t )\t $\n");

    printf("E\t\t E->TE'\t -\t -\t E->TE'\t -\t -\n");

    printf("E'\t\t -\t E'->+TE'\t -\t -\t E'->e\t E'->e\n");

    printf("T\t\t T->FT'\t -\t -\t T->FT'\t -\t -\n");

    printf("T'\t\t -\t T'->e\t T'->*FT'\t -\t T'->e\t T'->e\n");

    printf("F\t\t F->i\t -\t -\t F->(E)\t -\t -\n");

    return 0;
}

// LL(1) is a top-down parsing technique that reads input from Left to right, produces a Leftmost derivation and uses 1 lookahead symbol.
/*

LL(1) Parsing Table

Non-Terminal    i       +       *       (       )       $
E               E->TE'  -       -       E->TE'  -       -
E'              -       E'->+TE' -       -       E'->e   E'->e
T               T->FT'  -       -       T->FT'  -       -
T'              -       T'->e   T'->*FT' -       T'->e   T'->e
F               F->i    -       -       F->(E)   -       -



*/