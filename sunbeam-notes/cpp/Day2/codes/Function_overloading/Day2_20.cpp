#include<iostream> 
using namespace std; 

//return type is not considered in overloading 
//because catching value from the function is optional  

int add(int num1 , int num2)
{
    int result = num1 + num2; 
    return result; 
}
// void add(int  num1 , int num2)
// {
//     float result = num1 + num2; 
//     cout<<"Result : "<<result<<endl; 
// }
int main()
{
	add(10,20); 

    return 0;
}
