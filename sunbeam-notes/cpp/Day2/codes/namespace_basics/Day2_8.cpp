#include<stdio.h> 
namespace na
{
    int num1 = 10; 
} 
namespace nb
{
    int num1 = 20; 
}
int main()
{
     
    using namespace na; 
    printf("num1 : %d",num1);
    
    using namespace nb; 
    //printf("num1 : %d",num1);
    return 0;
}

/*
namespace na
{
    int num1 = 10;     
} 
int num1 = 20; 
int main()
{
    using namespace na; 
    //printf("num1 : %d",num1); // NOT OK  
    return 0;
}
*/
/* 
namespace na
{
    int num1 = 10;     
} 
int main()
{
    int num1 = 20; 
    using namespace na; 
    printf("num1 : %d",num1); 
    return 0;
}
*/ 
/*
namespace na
{
    int num1 = 10;     
} 
int main()
{
    using namespace na; 
    printf("num1 : %d",num1); 
    return 0;
}
*/ 

