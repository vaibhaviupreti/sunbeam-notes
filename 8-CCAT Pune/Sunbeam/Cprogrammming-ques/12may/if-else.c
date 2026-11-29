#include <stdio.h>
// check num1>num2 && num1>num3 => num 1 is greater
// else check num2>num3=> num2 is greater
//else num 3 is greater
int main()
{
    int num1 = 90, num2 = 80, num3 = 100;
    if (num1 > num2){
        if(num1>num3){
            printf("num 1 is the greatest");
        }
        else{
            if(num2>num3){
                printf("number 2 is the greatest");
            }
            else{
                printf("number 2 is the greatest");
            }
        }
    }    
    else
    {
        printf("hiii");
    }
}