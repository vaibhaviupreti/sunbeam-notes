#include<stdio.h>

//goto:- Jump stmt

// int main()
// {
   
//                 printf("\n Sunbeam Pune");
//                 goto lable1;//forward jump
//                 printf("\n Sunbeam Karad\n");// will never be executed
                
//                 printf("\n Sunbeam Kolhapur"); // will never be executed 
//     lable1:     printf("\n Sunbeam Satara");

// }

//============================

// int main()
// {
   
//  lable1:        printf("\n Sunbeam Pune");
//                 printf("\n Sunbeam Karad\n");
//                  goto lable1;//backward jump which results into infinite loop
//                 printf("\n Sunbeam Kolhapur"); // will never be executed 
//                 printf("\n Sunbeam Satara");  // will never be executed

// }
//==============================

// int main()
// {
    
//     int num1=10;
//     if(num1%2==0)//10%2=> 0 ==0=> 1
//     {
//         //true part
//         printf("\n num1 is even");
//         goto  lable1;
//     }
//     else
//     {
//         // false part
//          lable1:    printf("\n num1 is odd");
//     }

// }

//======================================

//  int main()
//  {


//     for(int i=0;i<5;i++)
//     {

//       printf("\n Sunbeam Pune");
//       printf("\n Sunbeam Karad\n");
//        goto lable1; 
//        printf("\n Sunbeam Kolhapur"); // will never be executed 
//        printf("\n Sunbeam Satara");  // will never be executed
//     }
 
//     lable1:printf("\n Hello Students...!");
// }