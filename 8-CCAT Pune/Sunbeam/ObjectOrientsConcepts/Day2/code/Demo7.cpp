#include<iostream>
using namespace std;
//combination of default argument and function overloading


void sum(int num1, int num2) // 2 number of int arguments
{
    cout<<"sum(int num1, int num2) sum="<<num1+num2<<endl;
}


//Case1: Differ in number of input arguments.
void sum(int num1, int num2, int num3)//3 number of int arguments
{
    cout<<" sum(int num1, int num2, int num3) sum="<<num1+num2+num3<<endl;
}

//Case2: Differ in data type of input arguments

void sum(double num1, double num2)
{
    cout<<"sum(double num1, double num2) sum="<<num1+num2<<endl;
}

// Case3: Differ at least in the sequence of the input arguments
void sum(int num1, double num2)
{
    cout<<"sum(int num1, double num2) sum="<<num1+num2<<endl;
}

void sum(double num1, int num2)
{
    cout<<"sum(double num1, int num2) sum="<<num1+num2<<endl;
}


//default argument and function overloading
void sum(int num1,int num2,int num3=0, int num4=0)
{
    cout<<"sum="<<num1+num2+num3+num4<<endl;
}
int main()
{
     //  sum(10,20,30);//more than one instance of overloaded function "sum" matches the argument 
    // sum(11.22,22.11);
   // sum(12,14.22);// 2 input 1st int 2nd double
  // sum(11,37);
}