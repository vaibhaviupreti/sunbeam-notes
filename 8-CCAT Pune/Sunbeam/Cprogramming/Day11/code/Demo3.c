#include<stdio.h>
//2-D Array => Combination of rows and columns
int main()
{
    
    //store student1 info
    // int rollNO=101;
    // int sub1=60 ; //Math
    // int sub2=70; //English
    // int sub3=80; //CF
    //         //   [0]  [1] [2]  [3]
    // int std1[4]={101, 60, 70 , 80};//1-D array

    // //store studen2 info

    // int std2[4]={102, 70,50,80};//1-D array

    //  //store studen2 info
    //   int std2[4]={103, 80,90,95};//1-D array

    int sarr[4][4]={ 101,60,70,80 , 102,70,50,80 ,  103,80,90, 95 ,  104 , 85,95,97 };

    /*
                
                         Array Notation
                         col[0]     col[1]      col[2]      col[3]

            row[0]      101         60          70          80
            
            row[1]      102         70          50          80

            row[2]      103         80          90          95

            row[3]      104         85          95          97
    
            name_of_array[row][col]=> to access an array ele
            sarr[1][2]=> 50
            sarr[0][3]=> 80
            sarr[3][1]=>85
    */

    // printf("\n arr eles arr[1][2]=> %d",sarr[1][2]);
    //  printf("\n arr eles arr[0][3]=> %d",sarr[0][3]);
    //   printf("\n arr eles arr[3][1]=> %d",sarr[3][1]);

    //access all ele of row 0
    printf(" %d ", sarr[0][0]);    // outer for loop => row and inner for loop => col
    printf(" %d ", sarr[0][1]);
    printf(" %d ", sarr[0][2]);
    printf(" %d ", sarr[0][3]);
    printf("\n");
    //access all ele of row 1
    printf(" %d ", sarr[1][0]);
    printf(" %d ", sarr[1][1]);
    printf(" %d ", sarr[1][2]);
    printf(" %d ", sarr[1][3]);
    printf("\n");
     //access all ele of row 2
    printf(" %d ", sarr[2][0]);
    printf(" %d ", sarr[2][1]);
    printf(" %d ", sarr[2][2]);
    printf(" %d ", sarr[2][3]);
    printf("\n");
     //access all ele of row 3
    printf(" %d ", sarr[3][0]);
    printf(" %d ", sarr[3][1]);
    printf(" %d ", sarr[3][2]);
    printf(" %d ", sarr[3][3]);

}