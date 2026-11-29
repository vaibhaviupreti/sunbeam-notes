#include<stdio.h>

//Accessing the 2-D array with for loop
int main()
{

    int arr[3][3]={10,20,30,  600,700,800,  11,22,33};//3*3=>9
       // 3*3       row[0]     row[1]         row[2]
       
       /*
                                  2-D Array Pointer Notation

                 
                                col[0]           col[1]          col[2]
                 row[0]          10              20              30
      Address=>   100            100             104             108              
    Inner add=>  arr+0       (*(arr+0)+0)     (*(arr+0)+1)   (*(arr+0)+2)
    Element =>              *(*(arr+0)+0)    *(*(arr+0)+1)  * (*(arr+0)+2)

                 row[1]         600               700               800
      Address=>  112            112              116                 120 
    Inner add=>arr+1       (*(arr+1)+0)    (*(arr+1)+1)        (*(arr+1)+2)
    Element =>             *(*(arr+1)+0)  *(*(arr+1)+1)      *(*(arr+1)+2)
                 row[2]         11               22                33
     Address=>   124           124              128                 132
    Inner add=>arr+2      (*(arr+2)+0)   (*(arr+2s)+1)          (*(arr+2)+2)
     Element =>          *(*(arr+2)+0)  *(*(arr+2s)+1)      *(*(arr+2)+2)

       */
    // printf("\n ele at row 0 col 0 =>%d", *(*(arr+0)+0));//600
    // //Access ele ata row 0 col 1
    // printf("\nele ata row 0 col1 =>%d ",*(*(arr+0)+1));//InnerAdrres+1*(scale factor)
    // //Access ele ata row 0 col 2
    // printf("\nele ata row 0 col 2 =>%d ",*(*(arr+0)+2));//InnerAdrres+1*(scale factor)


    // //Accessing the row 1 ele
    // printf("\n ele at row 1 col 0 =>%d", *(*(arr+1)+0));//600
    // //Access ele ata row 1 col 1
    // printf("\n ele at row 1 col 1 =>%d", *(*(arr+1)+1));//700
    // //Access ele ata row 1 col 2
    // printf("\n ele at row 1 col 2 =>%d", *(*(arr+1)+2));//800

    //  //Accessing the row 2 ele
    // printf("\n ele at row 2 col 0 =>%d", *(*(arr+2)+0));//11
    // printf("\n ele at row 2 col 1 =>%d", *(*(arr+2)+1));//22
    // printf("\n ele at row 2 col 2 =>%d", *(*(arr+2)+2));//33

    //outer for loop => row
    for(int row=0; row<3;row++)
    {
        //inner for loop => col
        for(int col=0;col<3;col++)
        {
            printf(" \t %d ",*(*(arr+row)+col));   
        }
        printf("\n");
    }
}

