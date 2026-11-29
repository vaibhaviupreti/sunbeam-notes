#include<stdio.h>

int main(void)
{
    int result;
    int i = 20,//20 
    j = 10;    //10
    result = add(i, j); //10 is stored in result
    printf("i=%d \n", result); //10
    return 0; // end
}

int add(int a, int b)//20 10
{
    int result;
    result = a + b; //30
    return result, a + b, a - b;//30,30,10
    // , comma operator: evaluates all but returns last one
}


// concept : comma operator behaviour