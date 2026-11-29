// 7. ).

#include <stdio.h>
int main()
{
int x = 0;
if (x++) //used:0-updated:1
printf("true\n");
else if (x == 1) //reached else if but now value of x is 1:true
printf("false\n");
return 0;
}

// Answers
// 1. true
// 2. false //answer
// 3. compile time error
// 4. run time error