#include<stdio.h>
//scale fator => It is size of data type of pointer
//Pointer arithmetic=>
int main()
{
    int num1=10;
    int * ptr=&num1;
    // ptr is pointer here

    printf("\n size of ptr pointer=%d",sizeof(ptr));//in case of 32-bit compiler => 4 byte
                                                //in case of 64-bit compiler => 8  byte
    // scale factor of pointer ptr=> size of data type of pointer
                                // ptr is int => sizeof(int)=>  4 byte
                                //hence scale factor of ptr = 4 byte

    char ch='A';
    char * cptr=&ch;
    printf("\n size of cptr pointer=%d",sizeof(cptr));//in case of 32-bit compiler => 4 byte
                                                //in case of 64-bit compiler => 8  byte
    // scale factor of char pointer cptr=> size of data type of pointer
                //cptr is char => sizeof(char)=> 1 byte

    


}