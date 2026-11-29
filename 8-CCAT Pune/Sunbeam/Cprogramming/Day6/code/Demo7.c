#include<stdio.h>

//for loop:-
// int main()
// {
//   //infinite loop
//      for(int i=1;i<=10;)//1<=10
//     {
//         printf("\n %d",2*i);//2*1=>2
//     }
//====================================

// int main()
// {
//   //infinite loop
//      for(int i=1; ;i++)//1<=10
//     {
//         printf("\n %d",2*i);//2*1=>2
//     }
// }
//========================================

// int main()
// {
//   //infinite loop
//     int i=0;
//      for(;;)//1<=10
//     {
//         printf("\n %d",2*i);//2*1=>2
//     }
// }
//=========================
// int main()
// {
//   //infinite loop
//      for(  )//not ok compiler error
//     {
//         printf("\n %d",2*i);//2*1=>2
//     }
// }
//==================================

// int main()
// {
//   //infinite loop
//     int i;
//     for(i=1;i<=10;i++);//11<=10=>0
//     {
//         //this block does not belong to for loop nay more
//         printf("\n %d",2*i);//2*11=>22
//     }
// }