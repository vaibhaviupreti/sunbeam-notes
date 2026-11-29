#include<stdio.h>

int main()
{

    int num1=10;
    printf("%4d\n",num1);//__10
    
    printf("%6d",num1);//____10

    printf("\n%-4dSunbeam",num1);//10__Sunbeam

    printf("\n%-6dSunbeam",num1);//10____Sunbeam

    double dvar= 12.34;
    printf("\n%lf",dvar); //12.340000
    printf("\n%6.2lf",dvar);    //_12.34
    printf("\n%9.2lf",dvar);//____12.34
}