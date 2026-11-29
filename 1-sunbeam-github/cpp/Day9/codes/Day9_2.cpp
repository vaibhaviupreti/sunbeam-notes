#include<iostream>
using namespace std; 

class Complex 
{
    private: 
    int real; 
    int imag; 
    public: 
    Complex( void )
    {   }
    Complex(int real , int imag) : real( real) , imag(imag)
    {   }
    void operator=(const Complex &other)
    {
        cout<<"void operator=(const Complex &other)"<<endl; 
        this->real = other.real; 
        this->imag = other.imag; 
    }
    //conversion constructor 
    Complex( int value)
    {
        cout<<" Complex( int value)"<<endl; 
        this->real = value; 
        this->imag = value; 
    }
    //conversion function 
    operator int( )
    {
        return this->real; 
    }
    void printRecord( void )
    {
        cout<<"Real : "<<this->real<<endl; 
        cout<<"Imag : "<<this->real<<endl; 
    }
};
int main()
{
    //user-defined to fundamental 
    Complex c1(10,20); 
    int real; 
    real = c1; 
    //c1.operator int( )
    cout<<real<<endl; 
    
    return 0;
}
