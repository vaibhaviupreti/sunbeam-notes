// 8. 

int main()
{
char ch1 = 256;
unsigned char ch2 = 256;
printf("Addition = %u \n", !ch1 + ch2);
}

// Answers
// 1. Addition = 255
// 2. Addition = 1-answer
// 3. Addition = 0
// 4. Addition = 512

// explanation:

// Signed char (ch1): Range is -128 to 127 (8 bits). Assigning 256 overflows; 
//256 % 256 = 0 (modulo 2^8), so ch1 = 0.

// !ch1 + ch2 = 1 + 0 = 1.