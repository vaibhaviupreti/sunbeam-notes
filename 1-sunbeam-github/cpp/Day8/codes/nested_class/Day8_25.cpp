#include<iostream> 

using namespace std; 

class Outer
{
    private: 
    int num1; 
    public: 
    class Inner // nested class 
    {
        private: 
        int num2; 
        public: 
        Inner( void ) : num2(20)
        {   }
        friend class Outer; 
    }; 
    Outer( void ) : num1(10)
    {   }
    void print( )
    {
        Outer outer; 
        cout<<outer.num1<<endl; 
        Outer::Inner in; 
        cout<<in.num2<<endl; 
    }
}; 
int main()
{
    Outer outer; 
    outer.print( );    
    return 0;
}
