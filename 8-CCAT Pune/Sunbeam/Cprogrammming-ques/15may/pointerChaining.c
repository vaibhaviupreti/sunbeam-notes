#include <stdio.h>
int main(){
    printf("\npointers chaining\n=================\n");

    //x is a variable having value x and address 100
    // pointer ptr_x is a variable that holds memory address of x.
    // pointer ptr_x also holds memory address, somewhere in RAM
    // we can access ptr_x memory via &ptr_x   
    // we can store ptr_x memory in another pointer named pptr_x 
    // * is for dereferencing, when applied before pointer variable, takes the control to the memory address stored in the respective pointer, and as a result it returns the value stored at that memory location, indirect way of accessing the value of the variable(by storing its address somewhere and locating it by address reference{stored in pointer} and dereferencing).

    // ---------------------------------
    // =           var x=10            =   
    // =        (address - 100)        =
    // =    --------------------       =
    // =        ptr_x = &x or 100      =
    // =        (address - 500)        =
    // =    --------------------       =
    // =     pptr_x = &ptr_x or 500    =
    // =        (address - 800)        =
    // =    --------------------       =
    // =                               =
    // =                               =
    // =                               =
    // =                               =
    // --------------------------------


    int x=100; //x is a variable which has some memory address in(RAM)
    // address of x is &x
    int * ptr_x=&x; //ptr_x is a pointer variable and * is for dereferencing
    int **pptr_x=&ptr_x; //we accessed &ptr_x address of ptr_x

    printf("\nvalue of x: %d",x);
    printf("\naddress of x: %u",&x);
    printf("\naddress at x accessed through pointer ptr_x: %u",ptr_x);
    printf("\nvalue at x accessed through pointer * ptr_x: %d",* ptr_x);
    printf("\nmemory address of * ptr_x: %d",&ptr_x);
    printf("\nmemory address of * ptr_x accessed by pointer pptr_x: %d",pptr_x);
}