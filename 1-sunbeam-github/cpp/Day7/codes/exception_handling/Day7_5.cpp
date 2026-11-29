#include<iostream> 

using namespace std; 
void acceptRecord(string msg , int &number)
{
    cout<<msg; 
    cin>>number; 
}
void printRecord(int res)
{
    cout<<"res : "<<res<<endl; 
}
int main()
{
    cout<<"Resource opened"<<endl; 
    int num1; 
    acceptRecord("num1 : ",num1);
    
    int num2; 
    acceptRecord("num2 : ",num2); 

    int res = num1 / num2; 
    printRecord(res); 

    cout<<"Resource close"<<endl;
    return 0;
}
