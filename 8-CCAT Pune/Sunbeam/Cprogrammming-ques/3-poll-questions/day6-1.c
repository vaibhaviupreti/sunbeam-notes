#include <stdio.h>
typedef int num;
int main()
{
num x = 15, y = 25;
num result = 0;
if (y % 5 != 0)
continue; //used within loop body:compile time error
else
result -= y;
printf("%d\n", result);
return 0;
}