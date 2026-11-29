//arr or arr+0: outer address of 0th row //**
//arr+1: jumps one row- takes at outer address of 1st row //**
//arr+2: jumps one row- takes at outer address of 2nd row

//*arr or *(arr+0)- takes at inner address of 0th row
//*(arr+1)- takes at inner address of 1st row
//*(arr+2)- takes at inner address of 2nd row

//*(arr+0)+0- inner address incremented to 0th/none
//*(arr+0)+1- inner address incremented to 1st col
//*(arr+0)+2- inner address incremented to 2nd col

//(*(*(arr+0)+0))- derefered that cell([0][0]) value
//(*(*(arr+0)+1))- derefered that cell([0][1]) value
//(*(*(arr+0)+2))- derefered that cell([0][2]) value


#include <stdio.h>

int main(){
    printf("\n2D array operations\n");
    // declaring 2d arrray:
    int arr[3][3]={10,20,30,100,200,300,11,12,13}; //size:4*(3*3)=36
    printf("\nOuter address of Array: %u",arr); //100-> outer address
    printf("\nOuter address of Array+1(without dereferencing..): %u",arr+1); //112-> 12 row jump

    // *arr+0 and *(arr+0)+0 are same      //100-> inner address
    // *arr+1 and *(arr+0)+1 are same      //100+1*4=> 104-> inner address

    printf("\nInner address of Array-row0: %u",*(arr)); //points inner-[0][0]
    printf("\nExpecting same output: %u",*(arr)+0);
    printf("\nExpecting same output: %u",*(arr+0)+0);

    // derefering arr for different rows:
    printf("\n\nInner address of Array-row0: %u",*(arr+0)); //100 0th row-no jump  
    printf("\nInner address of Array-row1: %u",*(arr+1));   //112 4*3=12 jump  
    printf("\nInner address of Array-row2: %u",*(arr+2));   //124 4*3=12 jump

    // moving 1 ahead from inner address, to reach at col-1
    printf("\nAcccessing columns of row 1: ");
    printf("%u",*(arr+1)+0);     //2086665132
    printf("\t%u",*(arr+1)+1);   //2086665136
    printf("\t%u",*(arr+1)+2);   //2086665140

    printf("\nstart of arr: %u",&arr); //100
    printf("\nmoving to the next memory location/ jumping complete array: %u",&arr+1);//100+1*9*4=>...+36
    printf("\nmoving to the next memory location/ jumping complete array: %u",arr+1);//this will take / jump to the next row only

    
    
    // printf("Address of Arr [0][1]: %u",);
    // printf("value at [0][1]: %u",);
   
    // for (int row=0;row<3;row++){
    //     for (int col=0;col<3;col++){
    //         printf(("%d",arr));
    //     }
    // }
}