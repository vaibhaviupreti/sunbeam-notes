#include<stdio.h>

// 1. Declaration or forward declaration 
//(signature of function=>return_type + function_name + paramter list inparameterlist inputs )
int add(int n1, int n2);

//2. Definition of function (signature of function + body of function=>logic)
      //10//30//50  20//40//60
int add(int n1, int n2)
{
    //body of a function
          //10+20=>30
          //30+40 => 70
          //50+60 => 110
    int res=n1+n2;    //logic
    return res;//30 //70 // 110
}

void hello()
{
    printf("\n Hello Students...!");
}

//main function is pre-declared but user defined(programmer defined)
//Entry point function
int main()
{

    int n1=10, n2=20;
    //Q. add n1 and n2 and print the result?
    int res=add(n1,n2);//3. function call;//logic
        //30
    printf("\n res=%d ",res);//30

    int n3=30, n4=40;
    //Q. add n3 and n4 and print the result?
    res=add(n3,n4);//logic
    //70
    printf("\n res=%d",res);//70

    int n5=50,n6=60;
    //Q. add n5 and n6 and print the result?
    res=add(n5,n6);//logic
    //110
    printf("\n res=%d",res);

    hello();//name_of_Funcction() //calling function hello
}