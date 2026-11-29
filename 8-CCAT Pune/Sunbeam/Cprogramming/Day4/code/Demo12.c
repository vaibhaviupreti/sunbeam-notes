#include<stdio.h>

//Bitwise op
//Bitwise OR | 
int main()
{

    int res= 10| 5;
    printf("\n int res= 10| 5 =%d ",res);
        /*

         Truth table for bitwise OR (|)

            LHS  RHS    LHS||RHS 
            0    0          0
            0    1          1
            1    0          1
            1    1          1
             int res= 10| 5;
         step1: 
                    Find the equv binary of given dec number
                    10 dec => 0000 1010 bin
                    5 dec=>   0000 0101 bin
         step2: After finding the equv binary of dec input perform the 
                   given bitwise op according to it's truth table(here 
                   bitwise OR |)

                    10 dec => 0000 1010 bin LHS
                    |
                    5 dec=>   0000 0101 bin RHS
                    -----------------------
                              0000 1111  => 15
        */


}