// 1. In switch case the values can be :

// Answers
// 1. Integer
// 2. Float
// 3. Character
// 4. Both 1 & 3-answer

#include <stdio.h>
enum Day {MON=1, TUE, WED}; // Enum: MON=1, TUE=2, WED=3
int main() {
    enum Day today = MON;    // Set today to TUE (2)
    switch (today) {
        case MON: printf("Monday\tvalue: %d",MON); break;
        case TUE: printf("Tuesday\n"); break;
        case WED: printf("Wednesday\n"); break;
    }
    return 0;
}