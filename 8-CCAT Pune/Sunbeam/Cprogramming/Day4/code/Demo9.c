#include<stdio.h>

//logical OR ||
int main()
{

           //LHS || RHS
    int res= 10 || 20; //logical OR (||)
        //   1 || 1 =>1
        printf("\n int res= 10 || 20=%d",res);
        
        res= (20!=20)|| -10;
        //    0      ||  1  => 1;
        printf("\n res= (20!=20)|| -10=%d",res);

    /*
        Paper Work
        //logical OR (||)
        int res=10||20;

        Truth table for logical OR (||)

            LHS  RHS    LHS||RHS 
            0    0          0
            0    1          1
            1    0          1
            1    1          1
    
    */
}