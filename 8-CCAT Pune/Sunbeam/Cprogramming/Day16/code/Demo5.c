#include<stdio.h>

union student
{
    //all the union elemnts will share the same memory
    int rollNo; //4 byte //element of union student
    char sec; //1 byte //element of union student
    double per; //8 byte //element of union student

};//end of union
//size of union= size of largets elemnt of union.


int main()
{

    union student us={65};
    printf("\n roll no=%d",us.rollNo);//65
    printf("\n sec=%c",us.sec);//'A'
    printf("\n size of union =%d",sizeof(union student));//8
    us.sec='C';
    printf("\n us.sec =%c",us.sec);//'C'
    printf("\n us.rollNo =%d",us.per);//67
    printf("\n us.per=%d",us.per);//67
}
