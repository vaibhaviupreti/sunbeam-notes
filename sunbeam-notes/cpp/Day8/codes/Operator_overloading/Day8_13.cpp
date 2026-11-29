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
    friend Complex operator++(Complex &other , int value); 
    /*
    //this = &c1 
    Complex operator++( int value)
    {
        Complex temp; 
        temp.real = this->real++; 
        temp.imag = this->imag++; 
        return temp; 

    }*/ 
}; 
// other = c1 
// value = 0 
//As a non-member function 
Complex operator++(Complex &other , int value)
{
    Complex temp; 
    temp.real = other.real++; 
    temp.imag = other.imag++; 
    return temp; 
}
int main()
{
    Complex c1(10,20); 
    Complex c2 = c1++; //operator++(c1, 0);
    c1.printRecord( ); //11 21 
    c2.printRecord( ); //10 20 
    return 0;
}

int main1()
{
    //Complex c1(10,20); 
    //As a memeber function 
    // Complex c2 = c1++; // c1.operator++(0); 
    // c1.printRecord( );  
    //c2.printRecord( ); 
    return 0;
}
