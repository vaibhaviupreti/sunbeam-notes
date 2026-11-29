#include<iostream> 

using namespace std; 

class Outer
{
    private: 
    int num1; 
    public: 
    class Inner
    {
        private: 
        int num2; 
        public: 
        Inner( void ) : num2(20)
        {   }
        void print( )
        {
            Outer out; 
            cout<<out.num1<<endl; 
            Inner in; 
            cout<<in.num2<<endl; 
        }
    }; 
    public: 
    Outer(void ): num1(10)
    {   }
}; 
int main()
{
    Outer::Inner in; 
    in.print( ); 
    return 0;
}
