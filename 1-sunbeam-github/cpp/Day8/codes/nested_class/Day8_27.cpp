#include<iostream> 

using namespace std; 

/* 
class Outer 
{
    public: 
    class Inner
    {

    }; 
}; 
int main()
{
    Outer outer; // Outer-class Object 
    Outer::Inner in; 
    return 0;
}
*/
class Outer  // Top-most class 
{
    private:
    class Inner// nested class 
    {

    }; 
    friend int main(); 
}; 
int main()
{
    Outer outer; // Outer-class Object 
    Outer::Inner in; 
    return 0;
}
