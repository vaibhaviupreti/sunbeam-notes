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
    void showRecord( )
    {

    }
    //const Complex * const this = &obj 
    void printRecord( void ) const 
    {
         
        //Complex * const ptr = (Complex *)this; 
        Complex * const ptr = const_cast<Complex *>(this); 
    }
};
//Using constant object, we can call only constant member function.

//Using non constant object, we can call constant 
//as well as non constant member function.

//If we want convert pointer to constant object 
//into pointer to non constant object 
//or reference to constant object into reference to non constant object 
//then we should use const_cast operator.

//Used to remove the const, volatile
int main()
{
    const Complex obj; 
    obj.printRecord( ); 
    return 0;
}
