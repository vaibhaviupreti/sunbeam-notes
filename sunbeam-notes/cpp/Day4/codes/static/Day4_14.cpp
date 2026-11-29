#include<iostream> 
using namespace std; 
class Math 
{
    public: 
    //                  2           3 
    static int pow(int base , int index)
    {
        int result = 1; 
        for(int i =1 ; i <= index ; i++)
        {
            result = result * base; 
        }
        return result; 
    }
}; 
int main()
{
    int result = Math::pow(2,3); 
    cout<<"result : "<<result; 
    return 0;
}
