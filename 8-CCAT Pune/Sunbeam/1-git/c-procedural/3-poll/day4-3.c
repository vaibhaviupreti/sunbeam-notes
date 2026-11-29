#include<stdio.h>
int main()
{
    int a,b,c,d,e;
    d=(a=printf("PG-DMC "), b=printf("PG-DESD"),printf(" ") , c=printf("PG-DITISS")); //
    e=++a, b++, c--, --d; //
    //
    printf(" %d %d %d %d",a++,--b,++c,d++); //
    return 0;
}


// solution 
// a=7|8|9
// b=7|8|7
// c=9|8|9
// d=9|8|9
// e=8 out of 8,7,9,8
// printf: PG-DMC PG-DESD PG-DITISS 8  7  9  8