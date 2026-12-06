// write a C program to implement a Recursive Descent Parser for the given grammar
/*

Function	Purpose
E()	Implements E → TE'
EP()	Implements E' → +TE' or ε
T()	Implements T → FT'
TP()	Implements T' → *FT' or ε
F()	Implements F → (E) or i

Remember these three important concepts:
- i – Represents an identifier.
- i++ – Moves to the next input character.
- return 1 – Indicates successful parsing; return 0 indicates failure.



*/

#include <stdio.h>
char input[100];
int i =0;
int E();
int EP();
int T();
int TP();
int F();

int E(){
    return T() && EP();
}
int EP(){
    if(input[i] == '+'){
        i++;
        return T() && EP();
    }
    return 1;
}

int T(){
    return F() && TP();
}

int TP(){
    if(input[i] == '*'){
        i++;
        return F() && TP();
    }
    return 1;
}

int F(){
    if(input[i] == 'i'){
        i++;
        return 1;
    }
    if(input[i]=='('){
        i++;
        if(E() && input[i] == ')'){
            i++;
            return 1;
        }
    }
    return 0;
}

int main(){
    printf("Enter the string");
    scanf("%s",input);
    if(E() && input[i] == '\0'){
        printf("String accepted ");
    }else{
        printf("String rejected ");
    }

    return 0;
}
