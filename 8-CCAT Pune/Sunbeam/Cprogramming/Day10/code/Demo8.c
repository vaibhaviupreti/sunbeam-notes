#include<stdio.h>
// difference between string in data section and string in OR data section
//manipulating strin in stack and RO data section
int main()
{
    char str1[6]={'a','b','c','d','e','\0'};//stack section  //string
    char str2[6]={'a','b','c','d','e','\0'};//stack section  //string
              

    // if(str1==str2)//here address of str1 and str2 will be compared which are not same
    // {
    //     printf("Same");
    // }
    // else
    // {
    //     printf("Not same");
    // }


    // printf("\n str=%s",str);//azcde
    char * ptr1="Sunbeam";//string => stored in RO(read only )data section
    char * ptr2="Sunbeam";//string => stored in RO(read only )data section
    if(ptr1==ptr2)//address compared
    {
        printf("Same");
    }
    else
    {
        printf("Not same");
    }
}