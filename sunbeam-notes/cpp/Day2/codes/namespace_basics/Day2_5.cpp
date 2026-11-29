#include<stdio.h> 
namespace na 
{
    int num1 = 10; 
    int num2 = 20; 
} 
namespace nb 
{
    int num3 = 30;
    int num1 = 40; 
} 
int main()
{
    printf("num1 : %d\n",na::num1); //10 
    printf("num2 : %d\n",na::num2); //20 

    printf("num2 : %d\n",nb::num3); //30 
    printf("num2 : %d\n",nb::num1); //40 
    return 0;
}