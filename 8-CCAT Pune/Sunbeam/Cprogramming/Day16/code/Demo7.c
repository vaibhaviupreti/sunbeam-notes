#include<stdio.h>

struct student
{

    int rollNO;
    char sec;
    double per;
} std; //std is variable of struct stuednt



int main()
{
    std.rollNO=101;
    std.sec='A';
    std.per=92.23;

         printf("\n RollNo=%d",std.rollNO);
         printf("\n sec=%c",std.sec);

     printf("\n per=%.2lf",std.per);
}