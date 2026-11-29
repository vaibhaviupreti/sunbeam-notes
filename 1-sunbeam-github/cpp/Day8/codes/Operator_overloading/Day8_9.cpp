#include<iostream> 

using namespace std; 

struct Point 
{
    int xPos; 
    int yPos; 
}; 
int main()
{
    struct Point pt1 = {10,20}; 
    struct Point pt2 = {30,40};
    struct Point pt3;  
    //pt3 = pt1 + pt2  
    pt3.xPos = pt1.xPos + pt2.xPos; 
    pt3.yPos = pt1.yPos + pt2.yPos; 
    return 0;
}
