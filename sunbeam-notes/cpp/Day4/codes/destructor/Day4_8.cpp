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
    Complex( int real , int imag )
    {
        cout<<"Complex( int real , int imag )"<<endl; 
        this->real = real; 
        this->imag = imag; 
    }
    void printRecord( void )
    {
        cout<<"Real : "<<this->real<<endl; 
        cout<<"Imag: "<<this->imag<<endl; 
    }
    ~Complex( ) 
    {
        cout<<"~Complex( )"<<this<<endl; 
    }
}; 

int main()
{
    Complex c1; 
    Complex c2; 
    Complex c3; 
    return 0;
}
