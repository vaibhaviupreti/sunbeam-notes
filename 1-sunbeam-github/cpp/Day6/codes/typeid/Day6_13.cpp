#include<iostream> 
#include<typeinfo>
using namespace std; 

class Base 
{
     public: 
     virtual ~Base( void )
     {  }
}; 
class Derived : public Base 
{

}; 
int main()
{
    Base *ptrBase = NULL; 
    cout<<typeid(ptrBase).name()<<endl;
    cout<<typeid(*ptrBase).name()<<endl; //throws the exception std::bad_typeid
    return 0;
}

int main1()
{
    Base *ptrBase = new Derived( ); // upcasting 
    cout<<typeid(ptrBase).name()<<endl;
    cout<<typeid(*ptrBase).name()<<endl; 
    return 0;
}





