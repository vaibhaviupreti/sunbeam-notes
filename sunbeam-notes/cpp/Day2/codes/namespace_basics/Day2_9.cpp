#include<stdio.h>
namespace na
{
    int num1 = 10; 
    struct Point 
    {
        int xPos; 
        int yPos; 
        void print( void )
        {
            printf("xPos : %d",xPos); 
            printf("yPos : %d",yPos); 
        }
    }; 
    namespace nb
    {
        int num3 = 30; 
    }
} 
int main()
{
    // using namespace na; 
    // Point pt1 = {10,20}; 
    // pt1.print( ); 
    
    na::Point pt1 = {10,20}; 
    pt1.print( ); 
    return 0;
}
