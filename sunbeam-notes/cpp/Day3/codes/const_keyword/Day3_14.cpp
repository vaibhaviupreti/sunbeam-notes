#include<iostream> 
using namespace std; 
class Test 
{
    private: 
    const int num1; 
    public: 
    Test(void ) : num1(0)
    {   }
    void printRecord( void ) 
    {   
        cout<<this->num1; 
    }
    
}; 
int main()
{
    Test t1;
    
    return 0;
}
