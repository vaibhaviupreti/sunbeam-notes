#include<iostream>
#include"MyCalc.h"
using namespace std;
//source file
//definition of constructor of class
MyMath::MyMath()
{
    num1=100;
    num2=200;
    cout<<"Inside the constructor of a class...!"<<endl;
}

void MyMath::add()
{

    cout<<"Sum="<<num1+num2<<endl;
}