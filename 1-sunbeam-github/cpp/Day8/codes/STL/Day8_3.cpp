#include<iostream> 
#include<queue> 
using namespace std;

int main()
{
    queue<int> q; 
    q.push(10); 
    q.push(20); 
    q.push(30);
    q.push(40);
    
    cout<<"Top most element is "<<q.front()<<endl; 

    while(!q.empty())
    {
        cout<<"Element popped is :"<<q.front()<<endl; 
        q.pop( ); 
    }

    return 0;
}
