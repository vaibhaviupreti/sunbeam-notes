//  logical NOT (!), pre-increment, post-increment, function arguments, and operator precedence. 

#include<stdio.h>

int function(int, int);

int main(void)
{
    int i = 121, a = 121, k;//i=122 a=122 
    k = function(!++i, !++a); //(!122 !122)=>1
    printf("i=%d a=%d k=%d\n", i, a, k);//122 122 1
    return 0;
}

int function(int m, int n)//0 0 
{
    int k;
    k = m++ + n++; //m=0,n=0=>0 (both inc to 1,1)
    return !k; //1
}


// // notes
// | Concept      | Explanation                                   |
// | ------------ | --------------------------------------------- |
// | `++i`        | Pre-increment → `i` becomes `122` immediately |
// | `!expr`      | Logical NOT → `!122 = 0`                      |
// | `m++ + n++`  | Use `m` and `n`, then increment (both were 0) |
// | `!k`         | `!0 = 1`                                      |
// | Final values | `i = 122`, `a = 122`, `k = 1`                 |
