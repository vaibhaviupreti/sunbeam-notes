// 2)
#include<stdio.h>
int main ()
{
int num1 = 12, num2 = 15;
if (num1 < 10 || num2 > 20) //12<10||15>20
printf ("Inside If! \n");
else if (num1 < 10 && num2 >= 15) //12<10-false && not checked
printf ("Inside 1st Else if! \n");
else if (num1 < 20 || num2 > 20)//12<20-true||not checked
printf ("Inside 2nd else if! \n"); //printed
else
printf ("Inside Else! \n");
return 0;
}
// A) Inside If
// B) Inside 1st Else if
// C) Inside 2nd Else if -ans
// D) Inside Else