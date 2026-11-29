#include <stdio.h>

int main(){
    int arr[5];
    arr[0]=100;
    // arr[1]=200; //this will set as 0 if not initialized
    arr[2]=200;
    arr[3]=300;
    arr[4]=400;

    for (int i=0;i<5;i++){
        printf("\nvalues in the array are:%d",arr[i]);
    }

}
