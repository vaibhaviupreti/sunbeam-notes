#include <stdio.h>
int main(){
    char ch=99;
    printf("%c-DAC-%d",ch-32,ch-12);//99-32=>67 -->C 99-12=>87-->87
    return 0;
}

// op: C-DAC-87

// key:
// 1. ascii starts with 65-90 [A-Z], 97-122 [a-z]
// 2. ascii capital in char data formatting 
// 3. ascii capital in %d integer data formatting 