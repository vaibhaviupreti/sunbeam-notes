#include<stdio.h>

// data type:-
int main()
{

    //Q. Why data type?
    /*Ans.
        1. How much memory is required to store the value
        2. It talks about nature of type of data
        3. Which operation is allowed and which opeation is not allowed   
    */

    //int num1=10;//num1 is variable => name given to the memory

    //Q. Gather the students info?
    // Ans:

    int rollNo=101;//4 bytes variable
    char sec='A';//1 bytes variable
    double per=92.23; // 8 bytes variable

    printf("\n Hello Sunbeam");
    printf("\n Hello Student");
    //Q. Proint the value of variables using printf()?
    //Ans:-
    printf("\n %d",rollNo); //101
    printf("\n %c",sec);//A
    printf("\n %.3lf\n",per);//92.230


    printf("\n rollNo= %d",rollNo); //rollNo=101
    printf("\n Sec=%c",sec);//Sec=A
    printf("\n Per= %.3lf",per);//Per=92.230


}