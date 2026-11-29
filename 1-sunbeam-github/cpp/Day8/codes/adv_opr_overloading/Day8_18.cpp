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
    friend ostream& operator<<(ostream &out , Complex &other); 
}; 
// ostream &out because if we create the copy copy ctor of ostream class is  called 
// but copy ctor of ostream class is protected so we need to pass it as a reference 
// we can use cout instead of out as well --- display state by calling parameterized ctor 
ostream& operator<<(ostream &out , Complex &other)
{
    out<<other.real<<endl; 
    out<<other.imag<<endl; 
    return out; 
}
int main()
{
    Complex c1(10,20); 
    Complex c2(30,40); 
    cout<<c1<<c2; //operator<<(operator<<(cout , c1) , c2 )  
    return 0;
}




