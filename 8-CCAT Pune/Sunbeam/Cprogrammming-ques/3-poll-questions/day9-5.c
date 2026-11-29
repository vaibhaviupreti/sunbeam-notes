#include<stdio.h>
void rec(char c); 

int main()
{
int n1 = 57; //57
rec(n1); //rec(57); (prints 9 <-recursion control returned)
}

void rec(char c) //57-go as int but save ascii(9)
{
if(c<48) //'9' on comparison becomes int 57<48:false 
// 48<48 (false)
// 47<48 (false)
return ; //return to previous rec(48);
rec(c-1);//56 //55 //54 //53 //52 //51 //50 //49 //48 //47(returns control on false)
rec(c-1);//56(8 <-) //55(7 <-) //54(6 <-) //53(5 <-) //52(4 <-) //51(3 <-) //50(2 <-) //49(1 similarly <-) //48(<-recursion control returned print 0)
// '9' is a character literal
// But its ASCII value is 57
// So c literally stores: 57 in memory

printf(" %c ",c); //prints ascii of saved ascii integers
//56
}


// c = 57 → this represents character '9' (ASCII value 57)
// But when comparing, the compiler promotes char to int

// So the check becomes:
// if (57 < 48) // false


//  CALL STACK 
// Each function call is waiting, printf has not executed yet.
// | rec(57) |   ← top of the stack (c = '9') ← waiting to print
// | rec(56) |   ← c = '8'
// | rec(55) |   ← c = '7'
// | rec(54) |   ← c = '6'
// | rec(53) |   ← c = '5'
// | rec(52) |   ← c = '4'
// | rec(51) |   ← c = '3'
// | rec(50) |   ← c = '2'
// | rec(49) |   ← c = '1'
// | rec(48) |   ← c = '0'
// | rec(47) |   ← base case hit (c < 48), returns immediately

// Now the calls return one by one, and each one prints its c:
// | rec(48) | → prints '0'
// | rec(49) | → prints '1'
// | rec(50) | → prints '2'
// | rec(51) | → prints '3'
// | rec(52) | → prints '4'
// | rec(53) | → prints '5'
// | rec(54) | → prints '6'
// | rec(55) | → prints '7'
// | rec(56) | → prints '8'
// | rec(57) | → prints '9'

