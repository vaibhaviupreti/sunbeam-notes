#include <stdio.h>
enum Boolean { FALSE, TRUE=0 }; 
// 0  0
int main()
{
    enum Boolean b1 = TRUE;//0
    enum Boolean b2 = FALSE;//0
    if (b1 == b2)
    {
        printf("Equal\n"); //prints this
    }
    else
    {
        printf("Not Equal\n");
    }
    return 0;
}