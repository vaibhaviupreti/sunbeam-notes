#include<stdio.h>

//Bitwise op
//Bitwise XOR ^
int main()
{

    int res=10^13;

    printf("\n int res=10^13=%d",res);//7

    /*
    
         Truth table for bitwise XOR (^)

            LHS  RHS    LHS^RHS 
            0    0          0
            0    1          1
            1    0          1
            1    1          0
         step1: 
                    Find the equv binary of given dec number
                    10 dec => 0000 1010 bin
                    13 dec=>  0000 1101 bin
         step2: After finding the equv binary of dec input perform the 
                   given bitwise op according to it's truth table(here 
                   bitwise XOR ^)

                 10 dec => 0000 1010 bin

                 13 dec=>  0000 1101 bin
                 --------------------------
                           0000 0111  => 7 dec
                           
    */
}