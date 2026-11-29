#include<iostream> 
using namespace std; 

void swap_object(int &n1 , int &n2)
{
    int temp; 
    temp = n1; 
    n1 = n2; 
    n2 = temp; 
}
void swap_object(double  &n1 , double &n2)
{
    double temp; 
    temp = n1; 
    n1 = n2; 
    n2 = temp; 
}
void swap_object(string  &n1 , string &n2)
{
    string temp; 
    temp = n1; 
    n1 = n2; 
    n2 = temp; 
}
int main()
{
    int a = 10 , b = 20; 
    swap_object(a,b); 
    cout<<"a : "<<a<<endl; 
    cout<<"b : "<<b<<endl; 

    double d1 = 10.1 , d2 = 20.2; 
    swap_object(d1,d2); 
    cout<<"d1 : "<<d1<<endl; 
    cout<<"d2 : "<<d2<<endl; 

    string s1 = "pune" , s2 = "karad"; 
    swap_object(s1,s2); 
    cout<<"s1 : "<<s1<<endl; 
    cout<<"s2 : "<<s2<<endl; 
    return 0;
}
