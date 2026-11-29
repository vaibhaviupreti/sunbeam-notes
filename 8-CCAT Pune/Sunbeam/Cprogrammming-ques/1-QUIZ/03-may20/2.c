// 2. 
void main()
{
while(1){
    if(printf("%d",printf("%d")))
        break;
    else
        continue;
}}
// Answers
// 1. 1 -ans
// 2. Infinite loop
// 3. Garbage value
// 4. 0



// dry run
   //  if(printf("%d",printf("%d")))
   //  if(printf("%d",returns 1/garbage)) //output: garbage
// reason : printf("%d") without an argument causes undefined behavior, returns any garbage value/ or may return 1, so decided to take garbage as ouput