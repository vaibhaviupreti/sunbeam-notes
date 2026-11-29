#include<iostream> 
#include<stack> 
using namespace std;

int main()
{
    stack<int> stk; 
    stk.push(10); 
    stk.push(20); 
    stk.push(30);
    stk.push(40);
    
    cout<<"Top most element is "<<stk.top()<<endl; 

    while(!stk.empty())
    {
        cout<<"Element popped is :"<<stk.top()<<endl; 
        stk.pop( ); 
    }

    return 0;
}
