// To write a C program to remove left factoring from a given grammar.
#include <stdio.h>
#include <string.h>

int main()
{
    char production[100], first[50], second[50], common[50];
    char lhs, *rhs, *pipe;
    int i = 0;

    printf("Enter production (A->abX|abY): ");
    scanf("%s", production);

    lhs = production[0];

    rhs = strstr(production, "->") + 2;
    pipe = strchr(rhs, '|');

    *pipe = '\0';

    strcpy(first, rhs);
    strcpy(second, pipe + 1);

    while (first[i] == second[i] && first[i] != '\0')
    {
        common[i] = first[i];
        i++;
    }

    common[i] = '\0';

    if (strlen(common) == 0)
    {
        printf("No Left Factoring Required");
    }
    else
    {
        printf("Grammar after Left Factoring:\n");
        printf("%c -> %s%c'\n", lhs, common, lhs);
        printf("%c' -> %s | %s\n", lhs,
               first + strlen(common),
               second + strlen(common));
    }

    return 0;
}
/*

| production | Stores the grammar. |
| strstr() | Finds the arrow ->. |
| strchr() | Finds the separator |. |
| strcpy() | Copies strings. |
| while | Finds the common prefix. |
| common[i] = '\0' | Ends the common prefix string. |
| strlen() | Finds string length. |

*/