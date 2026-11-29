#include <stdio.h>

// global variable
int num1=10;
// extern
extern int num2=11; //by default int
extern float num3=11; //by default int

int main(){
    // displaying global variable
    printf("\nnum1 :%d",num1);
    // displaying extern
    printf("\nnum2 :%d",num2);
    // displaying extern
    printf("\nnum3 :%d",num3);
}