#include<stdio.h>
//relational op
int main()
{

    int num1=10, num2=20;
             //10 < 20 =>true=> 1
    int res= num1<num2; //less than
    printf("\n int res= num1<num2=%d",res);//1
       //10  > 20 => false => 0 
    res=num1 > num2; //greater than
    printf("\n int res=num1 > num2=%d",res);//0

    num1=15;
    num2=15;
       // 15 <= 15 => true=> 1
    res= num1 <= num2; //less than or equal to
    printf("\n res= num1 <= num2=%d",res);//1
      //15 >= 15 => true => 1  
    res=num1>=num2 ;// greater than or equal to

    printf("\n res=num1>=num2=%d",res);//1

    //Q. find if the given numbers are equal or not
        // 15 == 15 => true => 1
     res= num1==num2;//equalt to
     printf("\n res= num1==num2=%d",res);

    //Q. find if the given numbers are inequal(not equal to) or not
      // 15 != 15 => false=> 0
    res=num1!=num2;//num1 is not equal to num2
    printf("\n res=num1!=num2=%d",res);

}