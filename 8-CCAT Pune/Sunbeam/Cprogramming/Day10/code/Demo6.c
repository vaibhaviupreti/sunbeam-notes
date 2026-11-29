#include<stdio.h>

//string :- char array ends with '\0' (NULL char or end of string)
int main()
{

    char arr[5]={'a','b','c','d','e'};//stack section //array of char
    char str[6]={'a','b','c','d','e','\0'};//stack section  //string
    char str1[]={'a','b','c','d','e','\0'};//stack section //string
    char str2[5]={'a','b','c'};//stack section //partial init => result into a stgring
    char str3[6]="abcde\0";//stack section //string
    char str4[6]="abcde";//stack section //string
    char * ptr="Sunbeam";//string => stored in ro(read only )data section
    
    //char arr1[5];
    for(int i=0;i<5;i++)
        printf("%c",arr[i]);

    printf("\n str=%s",str);//abcde
    printf("\n arr =%s",arr);//abcdeGarbagevalue => unexpected output
    // Note:- When we pritn the char array with %s format specifier
    //it will print the value in array followed by garbage value
    printf("\n str1=%s",str1);//abcde
    printf("\n str2=%s",str2);
    printf("\n str3=%s",str3);//abcde 
     printf("\n str4=%s",str4);
    printf("\n size of str1=%d",sizeof(str1));//1 byte 2 or 6 byte 
    //Note:- sizeof operator will produce output including '\0' in case
    //of string
    printf("\n size of str2=%d",sizeof(str2));
    printf("\n ptr=%s",ptr);//Sunbeam
    printf("\n size of ptr=%d",sizeof(ptr));//8 byte when compiler is 64-bit
                                            //4 byte when compiler is 32-bit
                                            
}