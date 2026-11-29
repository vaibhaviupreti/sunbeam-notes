#include<stdio.h>

//unsigned
int main()
{
    unsigned char num1=256;

    printf("\n num1=%d",num1);//0 
    num1=257;
    printf("\n num1=%d",num1);//1
    num1=258;
    printf("\n num1=%d",num1);//2 

    /*
        Paper work 
        to find unsigned char range
        unsigned char num1;// 1 byte=> 8 bit

        =2(res to the power 8) - 1
        =256-1
        =255
        unsigned char range 0 to 255
        
    */

    unsigned int num2=100;
    /*

        Paper work 
        To find out the range for unsigned int
         unsigned int num2; 4 byte => 4*8 => 32 bit

         =2(res to the power 32) -1 
         =4,294,967,296 -1 
         =4,294,967,295
        range for unsigned int from 0 to 4,294,967,295

    
    */

}