#include <stdio.h>

int main(){
    printf("\n2D array operations: ");
    // declaring 2d arrray:
    int arr[3][3]={10,20,30,100,200,300,11,12,13}; //size:4*(3*3)=36
    
    printf("hello....%u\n",arr);

    for (int row=0; row<3; row++){
        for (int col=0; col<3; col++){
            printf("\t%d",(*(*(arr+0)+0)));
            // printf("\t%d",(*(*(arr+[row])+[col])));
        }
        printf("\n");
    }

}