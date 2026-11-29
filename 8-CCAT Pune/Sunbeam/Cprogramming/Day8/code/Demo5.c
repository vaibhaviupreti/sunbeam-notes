#include<stdio.h>

//pointer to pointer
int main()
{
    int num1=10;
    int * ptr=&num1; // ptr is pointer to int and holding an address of num1
    int ** pptr=&ptr;
    int ***ppptr=&pptr;
    printf("\n pptr=%u",pptr);//address of ptr//Pptr=200 =>Address of ptr

    printf("\n *pptr=%u",*pptr);//address of num1//*pptr=>*(200)=>100 => address of num1

    printf("\n **pptr=%u",**pptr);//10// *(*pptr)=>*(100)=>10 

    printf("\n ***ppptr=%d",***ppptr);//10
}