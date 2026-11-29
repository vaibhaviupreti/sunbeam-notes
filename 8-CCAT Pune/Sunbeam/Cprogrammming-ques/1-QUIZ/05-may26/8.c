// 8. Output of given snippet?
#include<stdio.h>
int main()
{
char c[] ="SUNBEAM";
char *p =c;
printf("%s", p + p[3] - p[5]) ;
}
// Answers
// 1. SUNBEAM
// 2. UNBEAM-ans
// 3. BEAM
// 4. AM
