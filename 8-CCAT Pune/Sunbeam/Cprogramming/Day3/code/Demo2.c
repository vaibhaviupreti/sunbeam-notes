#include<stdio.h>

//signed
int main()
{

    signed char num1=128;//1 byte = 8 bit
    // or
    // char num1=129;// here num1 is signed bydefault
    printf("\n num1=%d",num1);//-128
    num1=129;
    printf("\n num1=%d",num1);//-127
    num1=130;
    printf("\n num1=%d",num1);//-126

    /*
                Paper work 
        Find the range of signed char
         signed char num1; // 1 byte => 8 bit

         =2(res to the power 8-1) - 1
         =128 - 1
         =127
         range of signed char -128 to 127

    */

   //int num1=100;//by default signed
   //or 
   signed int num2=100;
   /*

        Paper work
        Find signed int range
        signed int num1; //4 byte => 4*8=> 32 bit

        =2(res to the power 32-1 ) -1
        =2,147,483,648 - 1
        =2,147,483,647
        signed int range -2,147,483,648 to 2,147,483,647
   */

}