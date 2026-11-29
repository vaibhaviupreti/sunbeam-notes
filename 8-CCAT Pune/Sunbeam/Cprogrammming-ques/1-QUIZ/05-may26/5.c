// 5. Output of following snippet?
#include<stdio.h>
int main()
{
    int no[3]=[100,200,300]; //error here "{}" should be used
    printf("%d", no[1]);
}
// Answers
// 1. 200
// 2. 300
// 3. address of 200.
// 4. Compiler error .-ans