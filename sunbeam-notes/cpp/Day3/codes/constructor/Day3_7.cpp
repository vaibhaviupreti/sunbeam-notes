#include<iostream> 

using namespace std; 

class Complex 
{
    private: 
    int real; 
    int imag; 
    
    public: 
    Complex( void )
    {
        cout<<"Complex( void )"<<this<<endl; 
        this->real = 0; 
        this->imag = 0; 
    }
    void acceptRecord( void )
    {
        cout<<"Real : "; 
        cin>>real; 
        cout<<"Imag : "; 
        cin>>imag; 
    }
    void printRecord( void )
    {
        cout<<"Real : "<<this->real<<endl; 
        cout<<"Imag : "<<this->imag<<endl;
    }
}; 
int main()
{
    Complex c1; // OK; 
    Complex c2;
    Complex c3;
    cout<<&c1<<endl; 
    cout<<&c2<<endl; 
    cout<<&c3<<endl; 
    return 0;
}
