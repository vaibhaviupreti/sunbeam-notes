#include <stdio.h>
int main()
{
    short i = 0;
    float f = 1.0;
    do
        {
            printf("i=%d\t", i);//0 1 2 3 4 
            f += 0.1;
            i++;
        }
    while ((i < 5 && f < 2.0) || (i == 5 && f >= 2.0));
    return 0;
}

// trick:f may never exactly hit 2.0 → avoid equality checks

//Iter	i	f (approx)	Condition check                 	        Print?
// 1	0	1.1	           (0 < 5 && 1.1 < 2.0) → ✅ true	        i=0
// 2	1	1.2	           (1 < 5 && 1.2 < 2.0) → ✅ true	        i=1
// 3	2	1.3	           ✅	                                    i=2
// 4	3	1.4	           ✅	                                    i=3
// 5	4	1.5	           ✅	                                    i=4
// 6	5	1.6	           (5 == 5 && 1.6 >= 2.0) → ❌ false	        skip