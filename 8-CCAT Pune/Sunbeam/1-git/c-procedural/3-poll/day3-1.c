#include<stdio.h>
int main()
{
    int num1, num2;
    num1= sizeof(float)*4; //16
    num2= sizeof(double)*8; //64
    printf("%+d %+d %+d",num1,num2,num1-num2); //+16 +64 -48
    return 0;
}

// %+d → prints sign (+ or -) before number.