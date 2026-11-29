// 9. 

#include <stdio.h>
typedef enum {
CIRCLE = 1,
SQUARE,
TRIANGLE = 1,
RECTANGLE
} SHAPE; //enum alias: SHAPE
int main() {
SHAPE shape = CIRCLE; //shape is enum variable has value 1
printf("Shape: %d\n", shape); //Shape: 1
return 0;
}

// Which of the following options is true for the above code.
// Answers
// 1. Ambiguity error : CIRCLE and TRIANGLE have same number
// 2. Syntax Error : Enum name and variable name cannot be same
// 3. Runs successfully.
// 4. Error : Typedef cannot be used with enum