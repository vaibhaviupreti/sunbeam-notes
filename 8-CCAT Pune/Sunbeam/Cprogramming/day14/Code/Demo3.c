#include<stdio.h>
#define PRINT(var) printf(#var"=%d",var);

int main()
{
   PRINT(10); //printf(#10"=%d",10);
    //10=10
   int num1=20;
   PRINT(num1)// printf("num1""=%d",num1);
    //num1=20;
}
