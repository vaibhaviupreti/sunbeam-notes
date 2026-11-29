#include<stdio.h>
int main()
{
    int a=5;//5
    for (int i = 1; i<5; i++,a++)//i=1 5 |2 6 |3 7| 4 8
    printf("%d\t", a*i);// 5 12 21 32
    return 0;
}

// Check condition → i < 5

// Run body → printf("%d\t", a * i)

// Then increment → i++, a++