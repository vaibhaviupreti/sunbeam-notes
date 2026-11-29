#include<iostream> 
using namespace std; 
void print(void )
{
    static int num = 10;
    num++; 
    cout<<"num : "<<num<<endl;  
}
int main()
{
    ::print( ); //11
    ::print( ); //11
    ::print( ); //11 
    return 0;
}

// void print(void )
// {
//     int num = 10;
//     num++; 
//     cout<<"num : "<<num<<endl;  
// }
// int main()
// {
//     ::print( ); //11
//     ::print( ); //11
//     ::print( ); //11 
//     return 0;
// }
