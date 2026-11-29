// Aim: To check all operators
#include <stdio.h>

int main(){
    int num1=10,demo=5; 

    double num2=23.456;
    // operations
    int result1 = demo+ ++num1;
    int result2 = demo+ num1++;
    int result3 = demo+ ++num1;
    // int result4 = demo+ ++num1;
    // int result5 = demo+ ++num1;
    // int result6 = demo+ ++num1;
    // print stmts
    // demo=  num1=  result=
    printf("\ndemo+ ++num1= %d",result1); //num1=16(16+1->updated)
    printf("\ndemo+ num1++= %d",result2); //num1=16(old) & updated as 17
    printf("\ncurrent_num1= %d",result3); //num1=18(17+1->updated)
    printf("\ncurrent_num1= %d",num1); //num1=18(17+1->updated)

    int numx=0,numy=0;
    // operator precedence and operator usage:
    printf("\n\n1. comparison when x and y are 0 initially: \n\nresult: %d.",++numx && numy++||++numy);
    // with OR operator:
    // if LHS true then RHS will not be checked. produces result 1 without checking further.
    // check Demo15.c for more
    int x=0,y=0;
    printf("\n\n2. comparison when x and y are 0 initially: \n\nresult: %d.",++y||++x && y++);
    
    // with AND operator:
    // if LHS false then RHS will not be checked. produces result 0 without checking further.
    int a=0,b=0;
    printf("\n\n3. comparison2 grouping rules: %d",a++&&++a||b++); //0

    // printf expression evaluated and value will be saved then prints L to R
    // int a1,a2=............
    
    }