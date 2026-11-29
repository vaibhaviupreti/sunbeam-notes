#include<iostream> 

using namespace std; 
class Complex 
{
    private: 
    int real; 
    int imag; 
    
    public:
    //parameter-less ctor  
    Complex( void )
    {
        cout<<"Complex( void )"<<endl; 
        this->real = 0; 
        this->imag = 0; 
    }
    //parameterized ctor 
    Complex( int value)
    {
        cout<<"Complex( int value)"<<endl; 
        this->real = value; 
        this->imag = value; 
    }
    //parameterized ctor 
     Complex( int real , int imag )
    {
        cout<<"Complex( int real , int imag )"<<endl;  
        this->real = real; 
        this->imag = imag; 
    }
    void acceptRecord( void )
    {
        cout<<"Real : "; 
        cin>>real; 
        cout<<"Imag : "; 
        cin>>imag; 
    }
    void printRecord( void )
    {
        cout<<"Real : "<<this->real<<endl; 
        cout<<"Imag : "<<this->imag<<endl;
    }
}; 
int main()
{
    Complex arr[3] = {Complex(10,20) , Complex(30,40) , Complex(50,60)}; 
     for(int index = 0 ; index < 3 ; index++)
       arr[index].printRecord( ); 
    return 0;
}

int main2()
{
    Complex arr[3]; 
    for(int index = 0 ; index < 3 ; index++)
       arr[index].printRecord( ); 
    return 0;
}

int main1()
{
    Complex c1(10,20); 
    c1.printRecord( ); 
    return 0;
}
