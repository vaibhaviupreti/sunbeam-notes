#include <stdio.h>
int main(){
    int a=19,b=98;
    printf("Pune1998\r%d%d\b\b\b\b****",a,b);

    // each \b: moves back by 1 and overwrites the character after it
    printf("\nPune1234\b\b\b99"); //Pune1994
    return 0;
}
// output : ****1998

// explanation: 

// Print "Pune1998": Outputs Pune1998 (8 characters). Cursor is after 8.

// \r: Moves cursor to the start of the line (position 0).

// Print %d for a: Prints 19 (2 digits). Overwrites Pu with 19, so the line becomes 19ne1998. Cursor is after 19 (position 2).

// Print %d for b: Prints 98 (2 digits). Overwrites ne with 98, so the line becomes 19981998. Cursor is after 98 (position 4).

// \b\b\b\b: Moves cursor back 4 positions (from 4 to 0).

// Print ****: Prints **** starting at position 0, overwriting 1998 with ****. The line becomes ****1998. Cursor is after **** (position 4).