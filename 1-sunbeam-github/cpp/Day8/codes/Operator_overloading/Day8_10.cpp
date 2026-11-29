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
    friend int operator==(Complex c1 , Complex c2); 
    /*
     // As a member function 
    //this = &c1
    //other = c2; 
    int operator==(Complex other)
    {
        return this->real == other.real && this->imag == other.imag; 
    }
    */ 
}; 
// c1 = c1 
// c2 = c2 
int operator==(Complex c1 , Complex c2)
{
    return c1.real == c2.real && c1.imag == c2.imag; 
}
int main()
{
    Complex c1(10,20); 
    Complex c2(10,20); 
    int res = c1 == c2; // operator==(c1, c2); 
    if(res)
     cout<<"Same"; 
    else 
     cout<<"not same"; 
    return 0;
}

int main1()
{
    Complex c1(10,20); 
    Complex c2(10,20); 
    //int res = c1 ==  c2; //c1.operator==(c2) 
    // if(res)
    //  cout<<"Equal"; 
    // else 
    //  cout<<"not Equal"; 
    return 0;
}
