#include<stdio.h>

//2-D Pointer notation row level jump
int main()
{

    int arr[3][3]={10,20,30,  600,700,800,  11,22,33};//3*3=>9
       // 3*3       row[0]     row[1]         row[2]
       
       /*
                                  2-D Array
                 
                                col[0]      col[1]      col[2]
                 row[0]          10          20          30
      Address=>   100            100         104         108              

                 row[1]         600         700         800
      Address=>  112            112        116          120 

                 row[2]         11          22          33
     Address=>   124           124         128         132

       */

       printf("\n outer address of row [0]=%u",arr);//100 => outer address
       printf("\n inner address=%u",*(arr+0));//100//Inner address=> derefer the outer address
       printf("\n element at row[0] col[0]=%d",*(*(arr+0)));//10 //Element => derefer the inner address

       printf("\n outer address of row [1]=%u",arr+1);//row[1] outer address=> 112
       /*
            =arr+1
            =arr+1*(scalefactor* No. of col)
            =100+1*(4*3)
            =100+12
            =112 => row 1 outer address
       */
         printf("\n Inner address of row[1]=%u",*(arr+1));//Inner address of row[1]
         printf("\n Element at row[1]col[0]=%d",*(*(arr+1)));//Element at row[1]col[0] => 600
      
      
      
      
        printf("\n outer address of row [2]=%u",arr+2);////row[1] outer address=> 124
        
       /*
            =arr+2
            =arr+2*(scalefactor* No. of col)
            =100+2*(4*3)
            =100+24
            =124
       
       */
        printf("\n Inner address of row[1]=%u",*(arr+2));//Inner address of row[2]
         printf("\n Element at row[2]col[0]=%d",*(*(arr+2)));//Element at row[2]col[0] => 11
      
       
       
}