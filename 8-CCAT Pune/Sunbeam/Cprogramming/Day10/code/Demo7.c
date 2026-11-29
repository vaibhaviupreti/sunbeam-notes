#include<stdio.h>
// difference between string in data section and string in OR data section
//manipulating strin in stack and RO data section
int main()
{
    char str[6]={'a','b','c','d','e','\0'};//stack section  //string
              //     'z'
    str[1]='z';
    printf("\n str=%s",str);//azcde
    char * ptr="Sunbeam";//string => stored in ro(read only )data section
    ptr[1]='o';//as we are tring to modify the string stored in ro data section
    //it will result into runtime error as string is stored in read only data
    //section here
     printf("\n ptr=%s",ptr);//it will not be printerd as program has been 
     //aborted abnormally at line number 10(ptr[1]='o';);
}