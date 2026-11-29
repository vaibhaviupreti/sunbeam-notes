#include <stdio.h>
/* pattern:---
*
* *
* * *
* * * *
* * * * *

*/

#include <stdio.h>
int main(){
    int count = 5;
    for (int i=1;i<=count;i++){
        for(int j=1;j<=i;j++){
            printf("* ");
        }
        printf("\n");
    }
}