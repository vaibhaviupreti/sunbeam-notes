// 4. #include <stdio.h>
int main(void)
{
int arr[] = {11, 22, 12, 42, 58, 67};
int *ptr = (int*)(&arr+1);
ptr--;
printf("\nptrz=%u",*ptr+1);
}
// Answers
// 1. 67
// 2. Garbage
// 3. 23
// 4. 68-ans
