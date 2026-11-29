// 9. What will be the output of the code?
#include <stdio.h>
int main() {
    int arr[5] = {1, 2, 3, 4, 5};
    int *ptr = arr;
    *(ptr + 2) += *(ptr + 1) += *(ptr + 3);
    printf("%d ", arr[2]);
    printf("%d ", arr[1]);


    return 0;
}
// Answers
// 1. 2 1
// 2. 5 3
// 3. 9 6-ans
// 4. 9 2