#include<stdio.h>

// sizeof operator :-
int main()
{

    int rollNo=101;//4 bytes variable
    char sec='A';//1 bytes variable
    double per=92.23; // 8 bytes variable

    //sizeof with variable
    printf("\n sizeof rollNo=%d ",sizeof(rollNo));// 4
                                //4
    printf("\n size of Sec=%d",sizeof(sec));//1
                                  //1
    printf("\n size of per=%d\n",sizeof(per));// 8


    //sizeof with data type
    printf("\n sizeof int=%d",sizeof(int));//4
    printf("\n sizeof char=%d",sizeof(char));//1
    printf("\n sizeof float=%d",sizeof(float));//4
    printf("\n sizeof double=%d\n",sizeof(double));//4

    //sizeof with constant values
    printf("\n sizeof constant value 101=%d",sizeof(101));//4
    printf("\n sizeof constant value 92.23=%d",sizeof(92.23));//8 
    printf("\n sizeof constant value A=%d ",sizeof('A'));//'A'= 65 ASCII
    //                                      sizeof(65) => 4
    //Note:- when we pass the char const value to the sizeof operator it place the eqv.
    //ASCII value of resective char const into the operand part of sizeof operator
    //and return 4 as output because ASCII value is int value ans  sizeof int 4 byte

    printf("\n ASCII of B=%d",'B');//66
    printf("\n ASCII of b=%d",'b');//98
    printf("\n ASCII of char 0=%d",'0');//0  =='0'

    printf("\n ASCII of char 9=%d",'9');//57

    //sizeof with an expression
    printf("\n sizeof 10+12.23=%d",sizeof(10+12.23));//8
    //Note:- when we have an expression in sizeof operator it is going to return the 
    //size of largest operand




    

}
