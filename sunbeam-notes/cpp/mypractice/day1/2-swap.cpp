#include <stdio.h>

// int swap(int x, int y) // 10 20
// {
//     x = x + y; // x=30
//     y = x - y; // y=10
//     x = x - y; // x=30-10

//     printf("result: %d, %d", x, y);
//     return (x, y);
// }
void swap2(int *a, int *b)
{
    *a = *a + *b;
    *b = *a - *b;
    *a = *a - *b;
    printf("Swapped: %d %d\n", *a, *b);
}

int main()
{
    // (int x, int y) = swap(10, 20);
    printf("enter 2 numbers: ");
    int a = 0, b = 0;
    scanf("%d%d", &a, &b);
    swap2(&a, &b);
    return 0;
}
