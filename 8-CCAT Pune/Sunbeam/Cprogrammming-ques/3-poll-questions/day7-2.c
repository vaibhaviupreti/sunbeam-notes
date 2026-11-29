int main()
{
    int i = 10;//10
    while (i >= 0) //true
    {
        printf("%d\n", i); //10
        i -= 5+i==5; //order: +   ==   -=  
        //5+10=15==5(false/0) =>i-0=i(always) 
        //loop-infinite
    }
    return 0;
}

//+        ==           -=
//unary  comparison    assignment

// (high) U ASC BL(T)AC (low)
//UNARY* ARITH SHIFT COMPARISON* BITW LOGI TERNARY ASS* COMMA