#include<iostream> 

using namespace std; 

class Complex 
{
    private: 
    int real; 
    int imag; 
    public: 
    Complex( void )
    {
        cout<<"Complex( void )"<<endl; 
        this->real = 0; 
        this->imag = 0; 
    }
    Complex( int real , int imag )
    {
        cout<<"Complex( int real , int imag )"<<endl; 
        this->real = real; 
        this->imag = imag; 
    }
    void printRecord( void )
    {
        cout<<"Real : "<<this->real<<endl; 
        cout<<"Imag: "<<this->imag<<endl; 
    }
    ~Complex( )
    {
        cout<<"~Complex( )"<<endl; 
    }
}; 
int main()
{
    //int *ptr = (int*)malloc(sizeof(int)); 

    Complex *ptr = (Complex*)malloc(sizeof(Complex));
    free(ptr); 
    ptr = NULL;  
    return 0;
}

int main4()
{
    Complex *ptr = new Complex(10,20); 
    delete ptr; 
    ptr = NULL; 
    return 0;
}

int main3()
{
    Complex *ptr = new Complex( ); 
    delete ptr; // to avoid memory leakage 
    ptr = NULL; // to avoid dangling pointer 
    return 0;
}

int main2()
{
    Complex c1(10,20); // on c1 object parameterized ctor will get called 
    c1.printRecord( ); 
    return 0;
}

int main1()
{
    Complex c1; // parameter-less ctor will get called 
    c1.printRecord( ); 
    return 0;
}
