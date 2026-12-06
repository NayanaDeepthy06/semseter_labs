
//Aim: To generate target code from a Three Address Code statement.
/*
or the input a=b+c:
1. MOV R0, b – Moves b into register R0.
2. ADD R0, c – Adds c to R0.
3. MOV a, R0 – Stores the result in a.

*/

#include <stdio.h>
int main(){
    char result,op,op1,op2;
    printf("Enter the three address code \n");
    scanf("%c = %c%c%c",&result,&op1,&op,&op2);
    printf("Enter the target code :(a=b+c)\n ");
    printf("MOV RO,%c\n",op1);
    if(op == '+'){
        printf("ADD R0,%c\n",op2);

    }else if(op2 == '-'){
        printf("SUB R0,%c\n",op2);
    }else if(op == '*'){
        printf("MUL R0,%c\n",op2);
    }else if(op == '/'){
        printf("DIV R0,%c\n",op2);
    }else{
        printf("Invalid Operator");
    }
    printf("MOV %c,R0\n",result);
    return 0;

}