#include<iostream> 
using namespace std; 
// if i want to give same name to the function and number of parameters 
// are same then type of parameters must be different 
void add(int num1 , int num2)
{
    int result = num1 + num2; 
    cout<<"Result : "<<result<<endl; 
}
void add(int num1 , float num2)
{
    float result = num1 + num2; 
    cout<<"Result : "<<result<<endl; 
}
int main()
{
    ::add(10,20);
    ::add(10,20.1f);  
    return 0;
}
