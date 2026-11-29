// 1)
// Key Concepts: enum, switch, comma operator, &&, post/pre-increment, ASCII in case.
// What will be the output if the choice entered by user is 50
#include<stdio.h>
int main() {
    enum {num1=50, num2, num3}; // Sets num1=50, num2=51, num3=52 (enum counts up from 50)
    int n1=0, n2=0, n3=0;      // Initialize n1=0, n2=0, n3=0
    int ans;                    // ans is empty
    switch(num1) {              // Check num1 (50)
        case '2':               // '2' is ASCII 50, matches num1=50
        case '1':               // Code runs here (falls through from '2')
            ans = (n1=num3)-num2; // n1=52 (num3), ans=52-51=1
            n1++;                // n1=53
            switch(ans) {        // Check ans (1)
                case 1:          // ans=1, so run this
                    --ans;       // ans=0
                    if (ans) n2=num2; // ans=0, skip n2=num2 (n2 stays 0)
                    n2++;        // n2=1
                    break;       // Exit inner switch
                case 2:          // Skipped (ans=1)
                    ans++ || (n3=num3), ++n3;
                    break;
            }
            printf("%d %d %d %d", ans, n1, n2, n3); // Print 0 53 1 0
            break;           // Exit outer switch
        default:            // Skipped (num1 matches '2')
            printf("invalid");
    }
    return 0;
}
// A) 0 53 1 0 -ans
// B) Invalid
// C) 0 3 1 0
// D) 0 2 0 1