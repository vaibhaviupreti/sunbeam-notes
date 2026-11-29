// Assume input is given as 1234 5678
int main()
{
int a,b,c;
printf("Specify numbers\n");
c = scanf("%2d %2d",&a,&b);
printf("a=%d b=%d c=%d\n",a,b,c);
}
// Answers
// 1. a=12 b=34 c=2
// 2. a=12 b=56 c=10
// 3. a=1234 b=5678 c=9
// 4. a=12 b=34 c=5

// scanf("%2d %2d", &a, &b) reads two digits each:
// 1234 5678 is read as : 1234 (5678 not considered) → a=12, 34 (next); 5678 → b=34.
// note: If you enter one digit (e.g., 1), scanf waits for a second digit unless interrupted (e.g., by a space or Enter), ensuring two-digit input per %2d.

// c = scanf(...) returns 2 (two successful assignments).

// printf("a=%d b=%d c=%d\n", a, b, c) prints a=12 b=34 c=2.