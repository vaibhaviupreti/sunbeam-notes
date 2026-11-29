#include <stdio.h>
int main() {
    FILE *fptr = fopen("example.txt", "w+"); // Open file for read/write
    fputs("Hello123", fptr); // Write "Hello123" to file
    rewind(fptr); // Reset pointer to start
    fseek(fptr, 4, SEEK_SET); // Move to position 4 ('1')
    printf("Char at 4: %c\n", getc(fptr)); // Prints '1'
    fseek(fptr, -2, SEEK_END); // Move 2 back from end ('2')
    printf("Char at end-2: %c\n", getc(fptr)); // Prints '2'
    fclose(fptr);
    return 0;
}

// |H|e|l|l|o|1|2|3|
//  0 1 2 3 4 5 6 7