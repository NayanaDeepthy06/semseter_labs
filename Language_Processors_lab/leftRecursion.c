//To write a C program to eliminate immediate left recursion from a given grammar.

#include <stdio.h>
#include <string.h>
int main(){
    char production[50],alpha[20],beta[20];
    char lhs;
    char *rhs,*pipe;
    printf("Enter the production :");
    scanf("%s",production);
    lhs = production[0];
    rhs = strstr(production,"->")+2;
    pipe = strchr(rhs, '|');
    *pipe = '\0';
    if(rhs[0] == lhs){
        strcpy(alpha,rhs+1);
        strcpy(beta,pipe+1);
        printf("%c -> %s%c'\n",lhs,beta,lhs);
        printf("%c' -> %s%c'    |e\n",lhs,alpha,lhs);
    }else{
        printf("No left recursion");
    }

    return 0;
    
     // sicnce its the character everything related to it must be in single quotes 
  /*
  
| production | Stores the grammar production. |
| lhs | Stores the left-hand side non-terminal. |
| strstr() | Finds the -> symbol. |
| strchr() | Finds the | symbol. |
| strcpy() | Copies a string. |
| rhs[0] == lhs | Checks immediate left recursion. |
| rhs + 1 | Skips the first recursive non-terminal. |
  
  
  
  */
}
