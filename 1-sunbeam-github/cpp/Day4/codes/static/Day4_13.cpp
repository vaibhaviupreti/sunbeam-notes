#include<iostream>
using namespace std; 
class Chair
{
    private: 
    int height; 
    int weight; 
    static int price;  
    public: 
    Chair(int height , int weight)
    {
        this->height = height; 
        this->weight = weight; 
    }
    static void setPrice(int price)
    {
        Chair::price = price; 
    }
    static int getPrice( void )
    {
        return Chair::price; 
    }
    void display( )
    {
        cout<<"Height : "<<this->height<<endl; 
        cout<<"Weight : "<<this->weight<<endl; 
        cout<<"Price : "<<Chair::price<<endl; 
    }
}; 
int Chair::price = 200; 
int main()
{
    Chair c1(10,20); 
    Chair c2(30,40); 
    c1.display( ); 
    c2.display( ); 

    //c1.price = 1000; // MISLEADING 

    Chair::setPrice(1000);
    
    c1.display( ); 
    c2.display( ); 

    cout<<"Updated  price : "; 
    int price = Chair::getPrice( ); 
    cout<<"Price : "<<price; 
    return 0;
}
