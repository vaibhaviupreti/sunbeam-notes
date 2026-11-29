#include<stdio.h>

//void pointer
int main()
{
    
    //int arr[5]={10,20,30,40,50};//static array 
    //Note:-We can not grow or shrink the size static array at run time

    int num1=10;
    int * ptr=&num1;

    char ch='A';
    char * cptr=&ch;

    double dvar=123.23;
    double * dptr=&dvar;

    void  *  vptr;
    vptr=&num1;

    printf("\n value at vptr=%d",*(int*)vptr);//type casting void pointer to int pointer
                            
    //Note:- You can not derefer the void pointer directly, to derefere the 
    //void pointer you need to typecast it into respective type.
    //typecasting:- conveting from one type to another type.

    vptr=&ch;
    printf("\n value at vptr=%c",*(char*)vptr);//'A'

}    