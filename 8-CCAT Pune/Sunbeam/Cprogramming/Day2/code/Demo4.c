#include<stdio.h>

// printf() :-
int main()
{

    int rollNo=101;//4 bytes variable
    char sec='A';//1 bytes variable
    double per=92.23; // 8 bytes variable

//  Q. Print all the 3 variables value using single printf stmt?

    printf("rollNo=%d , sec=%c, per=%.2lf \n",rollNo,sec,per);
    
    //static inline int printf(const char *__format, ...)
    int r=printf("Sunbeam");//Sunbeam => 7 char 
    // prirtf stmt will print the string passed to it onto the terminal
    //and return the number of how many charectors it has printed onto the 
    //terminal.
    printf("\n r=%d",r);//7

    r=printf("RollNo =%d",rollNo);//RollNo =101
    //white space will be considered as 1 char
    printf("\n r=%d",r);//11
}