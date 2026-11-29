// 4)
#include<stdio.h>
int main()
{
for (int i = 1; i<=3; i++) //1 2 3
{
for (int j=3; j>=1; j--) //3 2 1
{
if (i % j == 0) 
continue;
printf ("i = %d j = %d\n", i, j); 
}
printf("\n");
}
return 0;
}
// take care for values : 2%1=>0 remainder
// explanation:
// i = 1
// j = 3 → 1 % 3 != 0 → print ✅
// j = 2 → 1 % 2 != 0 → print ✅
// j = 1 → 1 % 1 == 0 → continue ❌

// i = 2
// j = 3 → 2 % 3 != 0 → print ✅
// j = 2 → 2 % 2 == 0 → continue ❌
// j = 1 → 2 % 1 == 0 → continue ❌

// i = 3
// j = 3 → 3 % 3 == 0 → continue ❌
// j = 2 → 3 % 2 != 0 → print ✅
// j = 1 → 3 % 1 == 0 → continue ❌


//i-1 j-3 | i-1 j-2
//i-2 j-3 | i-2 j-1

// A)
// i = 1 j = 3
// i = 1 j = 2
// i = 1 j = 1
// i = 2 j = 3
// i = 2 j = 2
// i = 2 j = 1
// i = 3 j = 3

// B)
// i = 1 j = 3
// i = 1 j = 2
// i = 2 j = 3
// i = 3 j = 2

// C)
// i = 1 j = 1
// i = 2 j = 2
// i = 3 j = 3

// D)
// i = 1 j = 2
// i = 1 j = 1
// i = 2 j = 2
// i = 3 j = 3