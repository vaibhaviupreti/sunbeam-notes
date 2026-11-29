#include<stdio.h>
//bitwise NOT operation ~
int main()
{

    char num1=10; 
    char res=~num1;//  0000 1010 =>1111 0101
    printf("\n not of res=%d",res);//255 or 251 or 245

    /*

        Truth Table of bitwise NOT ~
        bitwise NOT operation
            step1: 
                    Find the equv binary of given dec number
                    10 dec => 0000 1010 bin
            step2: 
                    Perform the bit wise NOT opeartion as per truth table
                    10 dec => 0000 1010 bin
                             ~
                              1111 0101 
                    if MSB is 1 then value is '-ve' and if value is '-ve'
                    then perform step 3.(remember output is '-ve')
                    or if MSB bit is 0 that means the value is '+ve', hence 
                    need not to follow the step 3.  
            step 3:
                    take 2's complement of optained output of bitwise NOT.

                    Steps to findout 2's complement
                        A. Find the 1's complemet(invert the values => if input is 1 invert it 
                        into 0 and if input is 0 then invert it into 1).
                            1111 0101 
                            0000 1010  1's complement
                        B. After 1's complemnt what ever output you get at the end of step A
                           add 1 into it.
                            0000 1010 
                                    1
                            ----------
                            0000 1011 =>-11 dec
      
    */
}