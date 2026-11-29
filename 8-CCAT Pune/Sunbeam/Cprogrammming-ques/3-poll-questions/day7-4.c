#include <stdio.h>
int main()
{
    int i, j; //i=0 j=0
        for (i = 0; i < 2; i++)
        //1st time:i=0 j=0
        {
            for (j = 0; j < 2; j++)//for i=0,j=0,1
            {
                if (i == 1 && j == 1) break;//i=0,j=0 false
                if (i == 2 && j == 2) continue;//i=0,j=0 false
                printf("i=%d, j=%d ", i, j); //0 0 | 0 1 | 
            }//j=1(inc. after loop body executes) 
        }
    return 0;
}

// outer loop: i=0
    // inner loop j=0|1
    // 00(F) 01(F)

// outer loop: i=1
    // inner loop j=0|1
    // 10(F) 11(T)-break

// outer loop i=2
// condition fails-terminates