#include <stdio.h>
int main()
{
    int i = 10; //10 9 8 7 6 5 0
    int j = 0; //0 1
    while (i > 0) //10
    {
        printf("%d\n", i); //10 9 8 7 6 5
        if (i == 5) //5==5
            {
                i = (j++ % 2 == 0) ? (i - 5) : (i - 1); //i=0%2=0 true>> i-5=5-5=0 (out of loop)
            }
        else
            {
                i--; //
            }
    }
    return 0;
}