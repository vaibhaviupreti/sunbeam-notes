// dereferencing.c

#include <stdio.h>

int main(){
    int num1 = 100;
    int * ptr;
    // printing value of num1
    printf("value of num 1 is : %d\n",num1);
    * ptr = 1000; //updated value with the help of de referencing
    printf("updated value of num 1 is : %d\n",*ptr);

}