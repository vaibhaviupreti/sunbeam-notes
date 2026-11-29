
#include<iostream>
using namespace std;

//template
        //double          //int
template<typename T, typename R>

T sum(T num1,R num2)//double sum(double num1, int num2)
{
    return num1+num2;
}


int main()
{
    double result1;
    result1=sum<double , int>(12.23, 10);//this function call will be resolved at compile time
    cout<<"result1="<<result1<<endl;

}

// double sum(double num1,int num2)
// {
//     return num1+num2;
// }

// double sum(int num1,double num2)
// {
//     return num1+num2;
// }


// int sum(float num1,int num2)
// {
//     return num1+num2;
// }


// float sum(int num1,float num2)
// {
//     return num1+num2;
// }

