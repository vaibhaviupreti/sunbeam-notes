/* pointer */

#include <stdio.h>

int main(){
    int num1=10;
    double num2=12.23;
    char ch='A';
    // pointer variable for num1
    int * ptr_i = &num1;//compatible pointer type is 'int *'
    double * ptr_d = &num2;//compatible pointer type is 'double *'
    char * ptr_c = &ch; //compatible pointer type is 'char *'

    // use unsigned for getting address: (%d gives -ve values too)
    printf("\nnum 1's(int) address is: %u",&num1);
    printf("\nnum 1's(int) address is: %u",ptr_i);

    printf("\nnum 2's(double) address is: %u",&num2);
    printf("\nnum 2's(double) address is: %u",ptr_d);

    printf("\nchar address is: %u",&ch);
    printf("\nchar address is: %u",ptr_c);


    printf("\nSize of integer pointer is: %d",sizeof(ptr_i)); //8 - size of the address location 
    printf("\nSize of integer pointer is: %d",sizeof(* ptr_i)); //4 - size of the value stored

    printf("\nSize of double pointer is: %d",sizeof(ptr_d)); //8 - size of the address location 
    printf("\nSize of double pointer is: %d",sizeof(* ptr_d)); //8 - size of the value stored

    printf("\nSize of char pointer is: %d",sizeof(ptr_c)); //8 - size of the address location 
    printf("\nSize of char pointer is: %d",sizeof(* ptr_c)); //1 - size of the value stored


}
