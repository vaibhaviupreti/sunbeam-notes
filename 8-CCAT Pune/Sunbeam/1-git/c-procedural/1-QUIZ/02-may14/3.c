// 3. What will be the output of following program ?
#include <stdio.h>
void main()
{
int a=10;
switch(a){
case 5+5:
printf("Pune\n");
default:
printf("Karad\n");
}
}
// Answers
// 1. Pune
//    Karad -answer
// 2. Pune
// 3. Karad
// 4. Compile time error.

// swich case work with the operators
// case 5+5 evaluates to 10
// without break stmt it also executes the next sentence 