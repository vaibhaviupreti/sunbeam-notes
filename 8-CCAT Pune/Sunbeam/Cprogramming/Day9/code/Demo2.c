#include<stdio.h>

//Pointer arithmetic=>
//Note-> in case of 1 pointer and 1 constant value addition and substraction 
// is allowed
// in case of 1 pointer and 1 constant multiplication and division is not 
//allowed
int main()
{
    int num1=10; //address of num is 100
    int * ptr=&num1; //pointer to int
    
    printf("\n ptr=%u",ptr);//address of num1
    /*
        Paper work 
        ptr+1=> ptr+1* scalecfactor of pointer ptr
         //scale fator => It is size of data type of pointer
            => ptr+1*sizeof(int)
            => ptr+1*4
            =>100 +4
            => 104
    */
    printf("\n ptr + 1=%u",ptr+1); //pointer arithmetic
    
    
    printf("\n ptr-2=%u",ptr-2);//92
    /*
        Paper work 
        ptr-2=> ptr-2* scalecfactor of pointer ptr
         //scale fator => It is size of data type of pointer
            => ptr-2*sizeof(int)
            => ptr-2*4
            =>100 -8
            =>92
    */

    char ch='A';
    char * cptr=&ch;
    printf("\n cptr=%u",cptr);// address of ch is 200

    printf("\n cptr+2=%u",cptr+2); //202
     /*
        Paper work 
        LHS    RHS=>constant 
        cptr + 2

        cptr+2=> cptr+2* scalecfactor of pointer cptr
         //scale fator => It is size of data type of pointer
            => cptr+2*sizeof(char)
            => cptr+2*1
            =>200 +2
            => 202
    */

    printf("\n cptr-3=%u",cptr-3);//197

      /*
        Paper work 
        LHS    constant 
        cptr - 3

        cptr-3=> cptr-3* scalecfactor of pointer cptr
         //scale fator => It is size of data type of pointer
            => cptr-3*sizeof(char)
            => cptr-3*1
            =>200 -3
            => 197
    */


}