#include<stdio.h>

double mul(double n1, double n2)
{
    return n1*n2;
}

int main()
{
    
    // double mul(double n1, double n2)
    double (* ptr1) (double n1, double n2)=&mul;
    // or
    double (* ptr2) (double n1, double n2)=mul;

   double res= ptr1(12.45, 46.78);//calling the function with function pointer
    printf("\n res=%.2lf",res);

    res= ptr2(123.67,32.12);
    printf("\n res=%.2lf",res);
    
}