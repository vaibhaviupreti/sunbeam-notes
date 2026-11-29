#include<iostream> 
#include<typeinfo>
using namespace std; 

class Base 
{
     
}; 
class Derived : public Base 
{

}; 
int main()
{
    Derived *ptrDerived = new Derived( ); 
     cout<<typeid(ptrDerived).name()<<endl;
    cout<<typeid(*ptrDerived).name()<<endl; 
    return 0;
}

int main4()
{
    Base *ptrBase = new Base( ); 
    cout<<typeid(ptrBase).name()<<endl;
    cout<<typeid(*ptrBase).name()<<endl; 
    return 0;
}

int main3()
{
    Derived derived; 
    cout<<typeid(derived).name( );     
    return 0;
}

int main2()
{
    Base base; 
    cout<<typeid(base).name( );     
    return 0;
}

int main1()
{
    int number = 10; 
    cout<<"Type : "<<typeid(number).name( ); 
    return 0;
}
