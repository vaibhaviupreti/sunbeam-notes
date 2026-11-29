#include<iostream>
using namespace std; 

class Test 
{
    private: 
    int num1; 
    protected: 
    int num2; 
    public:
    Test( void ) : num1(10) , num2(20)
    {   }    
    friend void add( void ); 
};
//non-member function 
void add( void )
{
    Test t1; 
    int res = t1.num1 + t1.num2; 
    cout<<"res : "<<res<<endl; 
}
int main()
{
    ::add( ); 
    return 0;
}
 