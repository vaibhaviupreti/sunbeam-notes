#include<stdio.h>

//user defined function
int sum(int n1, int n2)
{
    return n1+n2;
        //10+20 => 30
        //30+40 => 70
}

int main()
{

    //pointer :- it is na variable used to store an adress of other variable
    //function pointer:- it is a variable used to store an address of a function 
    //Q. Print an address of a function
    printf("\n address of sum functiuon=%u",&sum);//address of a sum function
    // or
    printf("\n address of sum functiuon=%u",sum);//address of a sum function

    // int num1=10;
    // int * ptr=&num1;

   // int sum(int n1, int n2);//signature of sum function
   //1.
   int (*ptr1)(int n1, int n2)=&sum; //ptr1 is function pointer holding an address of sum function
    //sum(10,20);//calling sum function with it's name
    int res= ptr1(10,20);//calling the function with function pointer
    printf("\n res=%d",res);//30

    // int sum(int n1, int n2);//signature of sum function
    int (*ptr2) (int n1 ,int n2)=sum;//ptr2 is function pointer holding an address of sum function

    res=ptr2(30,40);//calling the function with function pointer
    printf("\n res=%d ", res); //70
}