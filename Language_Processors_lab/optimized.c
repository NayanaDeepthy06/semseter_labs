//Aim: To implement code optimization using constant folding.

/*
For the expression x=10+20:
1. The program reads the expression.
2. It displays the original code.
3. It performs the calculation during compilation.
4. It displays the optimized code as x=30.

*/
#include <stdio.h>
int main(){
    char result,op;
    int a,b,value;
    printf("Enter an Expression (x = 10+20)");
    scanf("%c = %d %c %d",&result,&a,&op,&b);
    printf(" the entered orginal expression is :");
    printf("%c = %d %c %d\n",result,a,op,b);
    if(op == '+'){
        value = a+b;
    }else if(op == '-'){
        value = a-b;

    }else if(op == '*'){
        value = a*b;
    }else if(op == '/'){
        value = a/b;
    }else{
        printf("Invalid Operator");
        return 0;
    }
    printf("\n Optimized code is \n");
    printf("%c = %d",result,value);
    return 0;
}