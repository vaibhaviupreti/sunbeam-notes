#include<stdio.h>

typedef struct student
{

    int rollNO;
    char sec;
    double per;
} std; //std nick or some other name to struct student.


int main()
{
    // struct student s1={};
    std s2={101,'A',92.23};// here we have declared the struct var with typedef
     printf("\n RollNo=%d",s2.rollNO);
         printf("\n sec=%c",s2.sec);

     printf("\n per=%.2lf",s2.per);
}