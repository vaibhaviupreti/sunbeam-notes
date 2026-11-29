#include<stdio.h>

//logical AND &&
int main()
{


    int res=10&&20; //logical AND (&&)
     //     1 && 1 =>1
    printf("\n int res=10&&20=%d",res);

    res= -11 && (10>20);
    //   1   &&  0 => 0
    printf("\n  res= -11 && (10>20)=%d",res);
        /*
            Paper work
                     LHS && RHS
              int res=10 && 20; logical AND &&

               truth table of logical AND &&
                LHS   RHS     LHS&&RHS
                0       0        0
                0       1        0
                1       0        0
                1       1        1

        
        */

}