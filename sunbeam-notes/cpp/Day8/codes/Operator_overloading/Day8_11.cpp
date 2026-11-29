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
    //overloading operator as non-member function 
     friend Complex operator-(Complex c1 , Complex c2); 
    
    /*
    //this = &c1; 
    //other = c2
    //As a member function 
    Complex operator-(Complex other)
    {
        Complex temp; 
        temp.real = this->real - other.real; 
        temp.imag = this->imag - other.imag; 
        return temp; 
    }
    */ 
}; 

//As a non-member function 
Complex operator-(Complex c1 , Complex c2)
{
    Complex temp;
    temp.real = c1.real - c2.real;
    temp.imag = c1.imag - c2.imag; 
    return temp; 
}
 
int main()
{
    Complex c1(40,40); 
    Complex c2(20,30); 
    //As a non-member function 
    Complex c3 = c1 - c2; // operator-(c1,c2); 
    c3.printRecord( ); 
    return 0;
}

int main1()
{
    Complex c1(40,40); 
    Complex c2(10,20); 
    //As a member function 
    Complex c3 = c1 - c2;// c1.operator-(c2); 
    c3.printRecord( );  
    return 0;
}
