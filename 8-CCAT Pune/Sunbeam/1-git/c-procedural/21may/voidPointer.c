#include <stdio.h>

int main(){
    printf("hello");
    
    // variables:
    int num1=10;
    char ch='A';
    double num2=125.123;


    // declaring void pointer
    void * vptr;
    vptr=&num1;
    // we need to typecast the void pointer before dereferring
    printf("\nvoid pointer value: %d and address of num 1: %d",*(int*)vptr,&num1);
    
}