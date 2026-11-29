#include<iostream> 

using namespace std; 
//template<typename X , typename Y> 
template<class X , class Y> 
class Point
{
    private: 
    X xPos; 
    Y yPos; 
    public: 
    Point( void )
    {   }
    Point(X xPos , Y yPos)
    {
        this->xPos = xPos; 
        this->yPos = yPos; 
    }
    void display( void )
    {
        cout<<"xPos : "<<xPos<<endl; 
        cout<<"yPos : "<<yPos<<endl; 
    }
}; 
int main()
{
    //Point<int , int> pt1(10,20); 
    
    //Point<double , double> pt2(1.3,2.1); 
    
    //Point<double , double> pt2(1.3,2.1); 
    //pt2.display( ); 

    Point<int , char> pt3(10,'A'); 
    pt3.display( ); 
    
    return 0;
}
