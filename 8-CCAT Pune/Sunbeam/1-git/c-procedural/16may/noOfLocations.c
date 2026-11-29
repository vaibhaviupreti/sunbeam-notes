// noOfLocations.c
#include <stdio.h>

int main(){
    // initializing variables
    int num1=10;
    int num2=20;
    //initializing pointers 
    int * ptr1 = &num1;
    int * ptr2 = &num2;
    // no of locations between the pointers
    int n = ptr1-ptr2;
        printf("Number of locations between the pointers are: %d",n);
}

// Logic used here is: 
// ptr1 and ptr2 stores address of num1(ie; &num1) and num2(ie; &num2)


//  NOTE:You cannot use other operation than -
//  error: invalid operands to binary + (have 'int *' and 'int *')
// when tried; int n = ptr1+ptr2;

