#include<stdio.h> //when header file inluded with<> then header will be searched in standard
//include directory or folder if found then will be included into your code else not found
//then error will be thrown.
#include"MyMath.h"// when header file included with "" then it will be searched in current directory or 
//folder if found then will be included if not found then searched in standard include directory or folder
//if found then will be included into your code else if not found then error will be thrown.

//Hello Student program
int main()//main is enty point fucnntion
{

    int res=add(10,20);
    printf("\n res=%d",res);
    //printf("\n Hello Students...!");//printing the message
    //1. command to create the .o or .obj file of source file
   // gcc -c MyMath.c Demo6.c

       //   result=> MyMath.o Demo6.o
    //2. Link the .o or .obj file
    //gcc MyMath.o Demo6.o

}