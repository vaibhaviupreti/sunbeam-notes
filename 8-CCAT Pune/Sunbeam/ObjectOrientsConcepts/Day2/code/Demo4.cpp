#include<iostream>
using namespace std;
//#define sum(a,b) (a+b)

//inline function
inline int sum(int a,int b)
{
    return a+b;
}  

int main()
{

    int res;

    res= sum(10,20);//(10+20)=> 30
    /*
        inline int sum(int a,int b)
{
    return a+b;
} 
    */
    cout<<"sum="<<res<<endl;
}
