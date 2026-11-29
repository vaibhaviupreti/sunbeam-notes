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
    void printRecord( void )
    {
        cout<<"Real : "<<this->real<<endl; 
        cout<<"Imag : "<<this->real<<endl; 
    }
};
int main()
{
    //fundamental to user-defined 
    int number = 10; // fundamental type 
    Complex c1; // user-defined 
    c1 = number; 
    //Complex(number); 
    c1.printRecord( ); 
    return 0;
}
