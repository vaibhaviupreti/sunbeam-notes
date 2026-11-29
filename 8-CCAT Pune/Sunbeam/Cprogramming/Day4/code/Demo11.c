#include<stdio.h>

//Bitwise op
//Bitwise AND & 
int main()
{

    int res= 10 & 5;
    printf("\n int res= 10 & 5 => %d ",res);
    /*
            Bitwise AND & 
            step1: 
                    Find the equv binary of given dec number
                    10 dec => 0000 1010 bin
                    5 dec=>   0000 0101 bin
            step2: After finding the equv binary of dec input perform the 
                   given bitwise op according to it's truth table(here 
                   bitwise AND &)

                    10 dec => 0000 1010 bin LHS
                    &
                    5 dec=>   0000 0101 bin RHS
                    -----------------------
                              0000 0000    => 0 dec     
    */
}