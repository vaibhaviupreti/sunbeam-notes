// 6. #include<stdio.h>
int main()
{
    int arr[]={1,2,3,4,5,6,7,8};
    int *p = arr;
    printf("%d  ",(*++p) + (*p));
    printf("%d  ", *p);
    printf("%d  ", ++*++p);
}
// Answers
// 1. 3 4 5
// 2. 4 4 5
// 3. 4 2 4-ans
// 4. Compiler dependent .