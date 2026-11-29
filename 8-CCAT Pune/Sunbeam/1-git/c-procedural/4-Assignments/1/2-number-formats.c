#include <stdio.h>

int main(){
    int num;
    printf("enter a number____ ");
    scanf("%d",&num);
    printf("decimal is: %d \n",num);
    printf("hexadecimal is: %x \n",num);
    printf("Octal is: %o \n",num);
    printf("ascii char is: %c \n",num);
}

/* Tested with 77: 
 enter a number____ 77
 decimal is: 77 
 hexadecimal is: 4d 
 Octal is: 115 
 ascii char is: M */