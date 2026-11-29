// here we understand how to pass arguments to the main function
// main() is Entry point for program execution, it's where the program starts running
// to pass args to main(), we can use command line args facilty: passing args to main() via terminal/cmd

#include <stdio.h>
#include <string.h>

int main(int argc,char * argv[]){
    printf("\nhello");
    printf("\nNumber of args passed via terminal: %d ",argc);
    printf("\nFirst arg passed via terminal is: %s ",argv[0]);
    printf("\nSecond arg passed via terminal is: %s ",argv[1]);
    printf("\nThird arg passed via terminal is: %s ",argv[2]);


    // atoi used to convert str val from terminal to integer values to perform several operations:
    char s1=argv[1];
    char s2=argv[2];
    char s = s1+s2;
    
    printf("\nsum of 2nd and 3rd args: %s",strcat(argv[1],argv[2]));

    int x = 100;
    printf("\n\n%5d%2d",x,x);
    
    // printf("sum of 2nd and 3rd args: %d",atoi(argv[1])+ atoi(argv[2]));
}