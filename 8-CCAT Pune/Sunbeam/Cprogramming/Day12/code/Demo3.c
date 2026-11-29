#include<stdio.h>


//Different 2-D array declarations
int main()
{

    int arr[3][3]={10,20,30,  600,700,800,  11,22,33};//3*3=>9
       // 3*3       row[0]     row[1]         row[2]

    int arr1[][3]={10,20,30, 600,700};//2 * 3 => 6
               // row 0      row1

    // int arr2[][3];//Not ok=> as row size of 2-d array not gine
    //aswell as not metioned the initializers list lead to compile time
    //error
           //col=>  0  1  2   0     1 2    0  1  2
    int arr3[][3]={{10,20  },{30, 600  },{700      }};//3 * 3 =>9 total ele
                // row 0      row1    row2            //9*4=> 36 byte size

    // int arr4[3][]={{10,20  },{30, 600  },{700      }}; //Not ok
    //Note:- in 2-D array declaration col size mandetory , if not given in declaration
    // then lead to compile time error.
    int arr5[3][3]; //ok

    printf("\n sizeof arr1=%d\n",sizeof(arr1));//6*4=> 24 byte
    for(int row=0;row<2;row++)
    {
        for(int col=0;col<3;col++)
        {
            printf(" \t %d",*((*(arr1+row)+col)));
        }
        printf("\n");
    }
     printf("\n sizeof arr3=%d\n",sizeof(arr3));//9*4=> 36 byte
  for(int row=0;row<3;row++)
    {
        for(int col=0;col<3;col++)
        {
            printf(" \t %d",*((*(arr3+row)+col)));
        }
        printf("\n");
    }

}

