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
    void printRecord( void )
    {
        cout<<"Real : "<<this->real<<endl; 
        cout<<"Imag : "<<this->imag<<endl; 
    }
};
//If we want to convert pointer of any type into pointer of 
//any other type then we should use reinterpret_cast operator.

//The reinterpret_cast operator can be used for conversions 
//such as char* to int*, or One_class* to Unrelated_class*, 
//which are inherently unsafe.

int main()
{
    Complex c1(10,20); 
    Complex *ptrComplex= &c1; 
    //int *iptr =(int*)ptrComplex; 
    int *iptr = reinterpret_cast<int*>(ptrComplex); 
    *iptr = 1000; 
    iptr = iptr + 1; 
    *iptr = 2000; 
    c1.printRecord( ); 
    return 0;
}
