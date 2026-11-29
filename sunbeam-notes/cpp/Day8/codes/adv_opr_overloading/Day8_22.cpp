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
    Complex(const Complex &other)
    {
        cout<<"Complex(const Complex &other)"<<endl; 
        this->real = other.real; 
        this->imag = other.imag; 
    }
    // this = &c2; 
    // other = c1; 
    Complex& operator=(const Complex &other)
    {
        cout<<"void operator=(const Complex &other)"<<endl; 
        this->real = other.real; 
        this->imag = other.imag;
        return *this;  
    }

    friend istream&  operator>>(istream &in , Complex &other); 
    friend ostream& operator<<(ostream &out , Complex &other); 
     
}; 
istream& operator>>(istream &in , Complex &other)
{
    cout<<"Real : "; 
    in>>other.real; 
    cout<<"Imag : "; 
    in>>other.imag; 
    return in; 
}
ostream& operator<<(ostream &out , Complex &other)
{
    out<<other.real<<endl;
    out<<other.imag<<endl; 
    return out;  
}
int main()
{
    Complex c1(10,20);
    Complex c2; 
    Complex c3 ; 
    c3 = c2 = c1; //c3.operator=(c2.operator=(c1))
    cout<<c1; 
    cout<<c2;
    cout<<c3; 
    return 0;
}




