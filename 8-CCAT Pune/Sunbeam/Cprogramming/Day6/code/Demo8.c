#include<stdio.h>

//do....while loop
//Exit contgrolled loop: termination conditoion will bechecked just before terminating
//the loop

int main()
{

    // 1.init loop var
    int i=1;
    do
    {   
        //very 1st time controll will enter inside the body of do while loop
        //without checking the termination condition
        //2. body of do .. while loop
        printf("\n %d",2*i);//2*1=> 2 // 2*2=> 4 // 2*3=>6// 2*4=> 8......2*10=> 20


        //3. modification of loop var
        i++;//1+1=> 2+1=3+1=>4 ....10+1=> 11

    }while(i<=10);//4.check for termination condition (while exiting the loop)
          //2<=10=>1  
          //3<=10=>1
          //4<=10=>1
          //10<=10=>1
          //11<=10=>0
}