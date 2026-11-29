#include<stdio.h>
#define abc(a,b) (a##b) // ## => token pasting=> combine the arguments

int main()
{
    abc(11,22);//calling abc macro
    //(a##b) =>(11##22) => 1122
    printf("\n %d",abc(11,22));

}