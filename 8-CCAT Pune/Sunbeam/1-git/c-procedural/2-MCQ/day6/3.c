// 3
#include<stdio.h>
enum demo {a, b=2, c};  //a=0 b=2 c=3
int main() {
    printf("%d %d %d %d\n", !c, ~a, b>>1, sizeof(a + b*c)); //0 -1 
    return 0;
}
// A) 1 1 2 4
// B) 1 -1 1 6
// C) 0 -1 4 4
// D) 0 -1 1 4
// Answer: D

// how?
// !c= !3= 0
// ~a=>~0 = -0-1 = -1
// b>>1 => 2>>1 => 2/2 1 time => 4
// sizeof(a + b*c) = all int = 4