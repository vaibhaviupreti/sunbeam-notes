#include<iostream>
using namespace std;
//default argument
             //100      200           
void sum(int num1 , int num2 , int num3=0 ,int num4=0)
{
                //100 +200+  0  + 0 => 300
    cout<<"sum="<<num1+num2+num3+num4<<endl;
}

// void add(int num1, int num2, int num3)
// {
//     cout<<"sum="<<num1+num2+num3<<endl;
// }
int main()
{
    //Q . add 4 int numbers ?

    //sum(10,20,30,40); //Note:- if we are passing all the arguments to the default value function
    //then priority will be given to the argument passed 

     //Q . add 3 int numbers ?
     // sum(11,22,33);//66
        sum(100,200); 

}