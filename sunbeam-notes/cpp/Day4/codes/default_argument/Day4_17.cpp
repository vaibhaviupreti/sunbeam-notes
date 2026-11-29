#include<iostream> 

using namespace std; 

class Complex 
{
    int real; 
    int imag; 
    public: 
    Complex(int real = 0 , int imag = 0) : real(real) , imag(imag)
    {   }
    void printRecord( )
    {
        cout<<"Real : "<<real<<endl; 
        cout<<"Imag : "<<imag<<endl; 
    }
}; 
int main()
{
    //Complex c1; 
    Complex c1(10,20); 
    c1.printRecord( ); 
    return 0;
}
