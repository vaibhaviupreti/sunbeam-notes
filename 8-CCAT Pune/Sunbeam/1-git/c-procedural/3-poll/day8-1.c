#include<stdio.h>

char demo(char ch1, char ch2, char ch3);  // function declaration

int main() {
    char ch = demo(~'D', ~'A', 'C'); 
    //~n = -(n + 1)
    // demo(-69, -66, 67) = -68
    printf("%c", ~ch); //-(-68+1) = 67 which is 'C' in char
    return 0;
}

char demo(char ch1, char ch2, char ch3) {//(-69, -66, 67)
    char result = 0;
    return result = ch1 + ch2 + ch3;//-68
}

// important
//Bitwise NOT → flips bits: ~n = -(n+1)