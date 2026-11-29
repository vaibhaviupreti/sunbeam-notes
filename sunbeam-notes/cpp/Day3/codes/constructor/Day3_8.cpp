#include<iostream> 

using namespace std; 
/*
    Complex class to demonstrate parameterized ctor 
    If we dont write any ctor inside the class then compiler generate 
    one ctor by default it is called default ctor (compiler defined ctor)
    Complex( )
    {
        ptr = NULL 
    }
    it is empty for the programmer , it is used to init data-member
    added by compiler eg : ptr ( if pointer added)
    compiler will not generate default parametrized ctor  
    // you must write the parameterized ctor 
*/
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
    //Complex c1(10,20); // 2 arg -- Parameterized 
    //Complex c2(10,20); // parameterized ctor 
    //Complex c3(100); // single argument parameterized 
    
    //Complex *ptr; // no ctor is called 
    
    //Complex(10,20); // annonymous object 
    //Complex(10,20).printRecord(); // annonymous object 
    
    //Complex c4 = 10; // Complex c4(10);  
    
    //Complex c5 = 10,20; // Complex c5(10) , 20 -- ERROR 
    
    //Complex c6( ); //function declaration 
    
    //Complex c7 = (10,20); 
    //c7.printRecord( ); 
    
    //Complex c8 = {10,20};  // 2 argument parameterized ctor 
    //c8.printRecord( ); 
    
    Complex c9{}; 
    c9.printRecord( ); 
    return 0;
}
