#include<iostream> 

using namespace std; 
inline int max( int a , int b)
{
    return a > b ? a : b; 
}
int main()
{
    int res = max(10,20); 
    cout<<"res : "<<res; 
    return 0;
}
