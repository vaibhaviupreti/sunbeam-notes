#include<iostream>
using namespace std; 
class A 
{
    public: 
    void add( ); 
    void sub( ); 
    void mult( ); 
}; 
class B 
{
    private: 
    int num1; 
    protected: 
    int num2; 
    public:
    B( void ) : num1(10) , num2(20)
    {   }    
    friend class A; 
};
//non-member function 
void A :: add( void )
{
    B t1; 
    int res = t1.num1 + t1.num2; 
    cout<<"res : "<<res<<endl; 
}
void A :: sub( void )
{
    B t1; 
    int res = t1.num1 - t1.num2; 
    cout<<"res : "<<res<<endl; 
}
void A :: mult( void )
{
    B t1; 
    int res = t1.num1 * t1.num2; 
    cout<<"res : "<<res<<endl; 
}
int main()
{
    A obj; 
    obj.add( ); 
    obj.sub( ); 
    obj.mult( ); 
    return 0;
}
 