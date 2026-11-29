#include<stdio.h>

//Pointer:-use to store an address of other variable
int main()
{
    int num1=10;
    int * ptr=&num1;//pointer to int //ptr is pointer variable which holding an address of num1.  
    //data_type * pointet_name=&_variable_name;


    printf("\n num1=%d",num1);//10
    printf("\n address of num1=%u",&num1);//address of num1=>100
    printf("\n ptr=%u",ptr);//address of num1 100
    printf("\n value at ptr=%d",*ptr);//10//value at ptr//dereferencing op

    char ch='A';
    char * cptr=&ch;
    printf("\n value at cptr=%c",*cptr);//'A'//dereferencing

    double dvar = 123.23;
    double* dptr=&dvar;
    printf("\n value at dptr=%.2lf",*dptr);//123.23//dereferencing

    printf("\n size of ptr=%d",sizeof(ptr));// 8
   
    printf("\n size of cptr=%d",sizeof(cptr));// 8
    printf("\n size of dptr=%d",sizeof(dptr));// 8 

     //Note:- //size of pointer var is compiler dependent in 32 bit compiler size of pointer 4 byte 
    //and for 64-bit compiler size of poionter var is 8 byte
    //(it is irrespective of it's data type)
    

}