#include<iostream> 

using namespace std; 

class Complex 
{
    private: 
    int real; 
    int imag; 
    public: 
    Complex( void ) : real(0) , imag(0)
    {   }
    Complex(int real , int imag) : real(real) , imag(imag)
    {   }
    void printRecord( void )
    {
        cout<<"Real :"<<this->real<<endl; 
        cout<<"Imag : "<<this->imag<<endl;
    }
    friend Complex operator+( Complex other , int value); 
    /*
    //As a member function 
    //this = c1 
    //                     5 
    Complex operator+(int value)
    {
        Complex temp; 
        temp.real = this->real + value; 
        temp.imag = this->imag + value; 
        return temp; 
    }*/ 
   
}; 
//                          c1          5 
Complex operator+( Complex other , int value)
{
    Complex temp; 
    temp.real = other.real + value; 
    temp.imag = other.imag + value; 
    return temp; 
}
int main()
{
    Complex c1(10,20); 
    Complex c2 = c1 + 5; // operator+(c1 , 5);  
    c2.printRecord( ); 
    return 0;
}

// int main1()
// {
//     Complex c1(10,20); 
//     Complex c2 = c1 + 5; // c1.operator+(5); 
//     c2.printRecord( ); 
//     return 0;
// }


