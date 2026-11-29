#include<iostream> 

using namespace std; 

class Complex 
{
    private: 
    int real; 
    int imag; 
    public: 
    Complex( void ) : real(0 ) , imag(0)
    {   }
    Complex(int real , int imag) : real(real) , imag(imag)
    {   }
    //this = &c2 
    // other = c1 
    Complex(const Complex &other)
    {   
        //shallow copy 
        cout<<"Complex(const Complex &other)"<<endl; 
        this->real = other.real; 
        this->imag = other.imag; 
    }
    void printRecord( void )
    {
        cout<<"real : "<<real<<endl; 
        cout<<"Imag : "<<imag<<endl;
    }
}; 

int main()
{
    Complex c1(10,20); 
    
    //copy ctor will get called on c2 object 
    Complex c2 = c1; // intialization 
    c2.printRecord( ); 
    
    return 0;
}
