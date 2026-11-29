#include<iostream> 

using namespace std; 

class Base 
{
    public: 
    Base( void )
    {  
        cout<<"Base( void )"<<endl; 
    }
    virtual ~Base( void )
    {  
        cout<<"~Base( void )"<<endl; 
    }
}; 
class Derived : public Base 
{
    public: 
    Derived( void )
    {  
        cout<<"Derived( void )"<<endl; 
    }
    ~Derived( void )
    {  
        cout<<" ~Derived( void )"<<endl; 
    }
}; 
int main()
{
    Base *ptrBase = new Derived( ); //upcasting  
    delete ptrBase; 
    return 0;
}

int main2()
{
    Derived *ptrDerived = new Derived( ); 
    delete ptrDerived; 
    return 0;
}

int main1()
{
    Base *ptrBase = new Base( ); 
    delete ptrBase; 
    return 0;
}
