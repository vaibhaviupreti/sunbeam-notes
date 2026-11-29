// Test : 
// use data type: signed and unsigned, character, int, long.
// small and large values
#include <stdio.h>
int main(){
    float a, b,result;
    char op;
    // str val;
    printf("enter first number: ");
    scanf("%f",&a);
    printf("enter second number: ");
    scanf("%f",&b);
    printf("numbers entered are, %f %f and \n",a,b);
    
    // 999999999 - accepts upto 9 digit number
    printf("choose operation: '+ - * /' ");
    scanf(" %c",&op);
    
    switch(op){
        case '+':
        result=a+b;
        printf("sum of a=%f and b=%f is %f.",a,b,result);

        case '-':
        result=a-b;
        printf("difference of a=%f and b=%f is %f.",a,b,result);

        case '*':
        result=a*b;
        printf("difference of a=%f and b=%f is %f.",a,b,result);

        case '/':
        result=a/b;
        printf("difference of a=%f and b=%f is %f.",a,b,result);
    }
}



