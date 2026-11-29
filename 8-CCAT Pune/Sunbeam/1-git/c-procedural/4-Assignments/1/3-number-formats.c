//Print the ASCII value of user entered character in decimal hexadecimal octal format and also print the character for user entered ASCII value

// Takes a character, prints its ASCII value in decimal, hex, octal, and the character itself.
// Takes an ASCII value (0–127), prints the matching character or an error if invalid.
#include <stdio.h>

int main(){
    int num;
    char c;
    printf("enter ASCII character: ");
    scanf("%c",&c);

    printf("ASCII character %c in decimal: %d \n",c,c);
    printf("...in octal: %o \n",c);
    printf("...in hex: %x \n",c);

}
