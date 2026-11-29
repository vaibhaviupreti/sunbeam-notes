#include<stdio.h>

//addition , multiplication and division is not allowed 
//int case of two pointer 
//Note-> substraction is allowed
int main()
{

    int num1=10;
    int * ptr1=&num1;//address of num1 =100
    int num2=20;
    int * ptr2=&num2; // address of num2= 104

    int n=ptr1-ptr2;//1

    printf("\n address of num1=%u",ptr1);
    printf("\n address of num2=%u",ptr2);
    printf("\n ptr1-ptr2=%d",n);
    /*        LHS - RHS
        int n=ptr1-ptr2=> (ptr1-ptr2)/(scalefactor of ptr1); // LHS and RHS both are pointer
                       =>  (100-104)/ sizeof(int)
                       => 4/4
                       =>1 
    
    */
   /*        LHS - RHS
        int n=ptr1-ptr2=> (424-420)/(scalefactor of ptr1); // LHS and RHS both are pointer
                       =>  (4)/ sizeof(int)
                       => 4/4
                       =>1 
    
    */

}