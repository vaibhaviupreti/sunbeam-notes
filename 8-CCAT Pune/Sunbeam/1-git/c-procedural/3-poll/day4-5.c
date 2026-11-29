#include <stdio.h>
int main()
{
    int y = 1;
    y= (y & (y = 2)),y++;//y=2(due to post incre)
    // but y is incremented to 3, after this line? or how did flow work?
    printf(" y=%d\n", y);
    return 0;
}

// clear the doubt later....

// , operator Evaluates from left to right
// (y & (y = 2)),y++   
// in this, (y & (y = 2)) will be evaluated first
// (1 & (y = 2))  left operand y & ... already fetched before right side
// it will be like 1 & 2=false or 0
// after comma y++ becomes 2++ = 3 but 2 assigned


// The first part assigns to y.
// The second part just increments y, but its result is not stored.
// but here  y= (y & (y = 2)),y++;//y=2(due to post incre).. Due to post increment the volume 2 was assigned.. What about this? Because Y++ is in this expression ... It returns and saves the value 2, y++ increment is overridden, then how again 3? 


