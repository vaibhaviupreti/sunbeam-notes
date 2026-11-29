#include<iostream> 
using namespace std;
class Complex 
{
    private: 
    int real; 
    int imag; 
    public: 
    void acceptRecord( void )
    {
        cout<<"Real : "; 
        cin>>real; 
        cout<<"Imag : "; 
        cin>>imag; 
    }
    void printRecord(void)
    {
        cout<<"Real : "<<real; 
        cout<<"Imag : "<<imag; 
    }
    //this = &c1 
    //other = c2; 
    Complex sum(Complex other)
    {
        Complex temp; 
        temp.real = this->real + other.real; 
        temp.imag = this->imag + other.imag; 
        return temp; 
    }
}; 
int main()
{
    Complex c1; 
    c1.acceptRecord( ); // 10 20 
    Complex c2; 
    c2.acceptRecord( ); // 30 40 
    Complex c3; 
    c3 = c1.sum(c2); 
    return 0;
}
