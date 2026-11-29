#include<stdio.h>
int main()
{
    int a,b,c;
    // Option 1 
    printf("hi\n");
    scanf("%d%d%d\n",&a,&b,&c);//in-correct b/c \n and & absent
    printf("%d%d%d",a,b,c);
    return 0;
}

// \n causes input hang waits for 4th output
// It waits for one or more whitespace characters, including a new Enter.
// If the newline doesn’t arrive (i.e., Enter key), it hangs, waiting for that input.


