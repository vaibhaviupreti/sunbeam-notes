#include <stdio.h>
#include <stdlib.h>

int main() {
    int n = 5; // Size of array
    printf("Step 1: Requesting memory for %d integers\n", n);

    // Step 2: malloc returns a void* pointer
    void *void_ptr = malloc(n * sizeof(int));
    printf("Step 2: malloc returned void* address: %p\n", void_ptr);

    // Step 3: Check if allocation was successful
    if (void_ptr == NULL) {
        printf("Memory allocation failed!\n");
        return 1;
    }

    // Step 4: Cast void* to int*
    int *arr = (int *)void_ptr;
    printf("Step 3: After casting, int* address (arr): %p (same as void*)\n", (void *)arr);
    printf("Step 3: After casting, int* address (arr): %p (same as void*)\n", arr);
    printf("Step 3: After casting, int* address (arr): %p (same as void*)\n", *arr);

    // Step 5: Initialize and access the array
    printf("Step 4: Initializing array elements\n");
    for (int i = 0; i < n; i++) {
        arr[i] = (i + 1) * 10; // Store values: 10, 20, 30, 40, 50
        printf("  arr[%d] = %d stored at address: %p\n", i, arr[i], (void *)(arr + i));
    }

    // Step 6: Display the array
    printf("Step 5: Accessing array elements\n");
    printf("Dynamic array: ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }
    printf("\n");

    // Step 7: Demonstrate pointer storage and access
    printf("Step 6: arr holds base address: %p\n", (void *)arr);
    printf("  Accessing via pointer arithmetic: *(arr + 1) = %d\n", *(arr + 1));

    // Step 8: Free the memory
    printf("Step 7: Freeing memory\n");
    free(arr);
    printf("Memory freed, arr still points to: %p (but should not be accessed)\n", (void *)arr);

    return 0;
}