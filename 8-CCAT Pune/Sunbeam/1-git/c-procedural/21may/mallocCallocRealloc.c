#include <stdio.h>
#include <stdlib.h>
int main(){

    int arr[5]={10,20,30,40,50}; //static array

    // malloc()
    // malloc(5*sizeof(int)); //this returns base address of array
    // int *ptr = (int*) malloc(5*sizeof(int));

    // calloc()
    int *ptr = (int*)calloc(5,sizeof(int));

    *(ptr+0)=10; // or ptr[0]=10;
    ptr[1]=20;
    ptr[2]=30;
    ptr[3]=40;
    ptr[4]=50;

    for (int i=0;i<5;i++){
        printf("\n value: %d",ptr[i]);
    }

    // free(ptr);

    // realloc:
    ptr=(int *)realloc(ptr,7*sizeof(int));
    printf("\nafter resize");
    *(ptr+5)=60; //or ptr[5]=60;
    ptr[6]=70;

    for (int i=0;i<7;i++){
        printf("\n value-%d :%d ",i+1,ptr[i]);
    }

    // free(ptr);

    // realloc - 2nd time -giving false values
    // ptr=(int *)realloc(ptr,7*sizeof(int));
    // printf("\nafter resize");
    // *(ptr+5)=660; //or ptr[5]=60;
    // ptr[6]=770;

    // for (int i=0;i<7;i++){
    //     printf("\n value-%d :%d ",i+1,ptr[i]);
    // }

    ptr= (int *)malloc(3*sizeof(int));//3* 4

    ptr[0]=11;
    ptr[1]=12;
    ptr[2]=13;

    printf("\nnew values: ");
    
    for (int i=0;i<7;i++){
        printf("\n value-%d :%d ",i+1,ptr[i]);
    }


}