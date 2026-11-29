#include<stdio.h>
int main(void)
{
int no1 = 100, no2=150;  //no1: 100     no2=150     
int *p = &no2, *pp = p;  //*p = 2000, *pp = 2000
*pp = no1; //*pp means at-no2= 100
++*pp; //*pp means at-no2 becomes:101 
printf("no1=%d *p=%d *pp=%d\n", no1, *p); //no1=100      *p=102      *pp=102
return 0;
}

// check sequence of execution of printf???