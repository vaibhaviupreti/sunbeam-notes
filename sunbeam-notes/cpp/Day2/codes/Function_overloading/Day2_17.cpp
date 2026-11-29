#include<iostream> 
using namespace std; 
//if function name is same and type of parameters are same 
// then number of parameters must be different  
void add(int num1 , int num2)
{
    int result = num1 + num2; 
    cout<<"Result : "<<result<<endl; 
}
void add(int num1 , int num2, int num3)
{
    int result = num1 + num2 + num3; 
    cout<<"Result : "<<result<<endl; 
}
int main()
{
    ::add(10,20);
    ::add(10,20,30);  
    return 0;
}
