#include <stdio.h>
int main( void )
{
    int i = 1, j=0;
    j = (i++ && (i == 1)); 
    int k=0;
    k+=k++ + ++k + k++;
    printf("\n i=%d j=%d",i, j);
    printf("\nk: %d",k);
    return 0;
}
// Answers
// 1. i=1 j=1
// 2. i=2 j=0
// 3. i=1 j=0
// 4. i=2 j=1


//1++=2 ,j = 2 && 1 = 1