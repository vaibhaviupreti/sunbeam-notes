#include <stdio.h>

int main(){
    //Below 2 arr strings will have different address locations
    int str1[] = {'a','b','c','\0'}; 
    int str2[] = {'a','b','c','\0'}; 

    if(str1==str2) //100==200 - address will be compared which are not same 
    printf("\nsame");
    else
    printf("not same"); 


    // string in RO data section 
    //  S   u   n    b e a m
    // 200 201 202   .....
    // Above is stored in stack when any ptr initializes it
    char * ptr1 = "Sunbeam"; //ptr1 will point to 200
    char * ptr2 = "Sunbeam"; //ptr2 will point to 200

    if(ptr1==ptr2) 
    printf("\nptr same");
    else
    printf("\nptr not same\n"); 

    // printf("\n test: %d",gets(str1));


    // extra:
    int a = 10;
    int *aptr = &a;
    printf("\nThe address of num is: %p\n", (void*)&a);
    printf("The address of num is: %p\n", aptr);
    printf("The value of ptr is: %p\n", (void*)aptr);
    return 0;

}