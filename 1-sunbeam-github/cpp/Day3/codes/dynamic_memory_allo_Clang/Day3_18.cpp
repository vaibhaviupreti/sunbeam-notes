#include<iostream> 
using namespace std; 
int main()
{   
    // void* calloc(size_t size , size_t size); 
    int *ptr = (int*)calloc( 3 , sizeof(int)); //12 bytes 
    if(ptr!=NULL)
    {
        ptr[0] = 10; 
        ptr[1] = 20; 
        ptr[2] = 30; 
       
        ptr = (int*)realloc(ptr , 5 * sizeof(int)); // 20 bytes 
        if(ptr!=NULL)
        {
            ptr[3] = 40; 
            ptr[4] = 50; 
            for(int index = 0 ; index < 3 ; index++)
                cout<<ptr[index]<<endl; 
        }
        free(ptr); // to avoid memory leakage  
        ptr = NULL; // to avoid dangling pointer 
    }
    else 
      cout<<"Malloc failed"<<endl; 
    return 0;
}
int main3()
{   
    // void* calloc(size_t size , size_t size); 
    int *ptr = (int*)calloc( 3 , sizeof(int)); 
    if(ptr!=NULL)
    {
        ptr[0] = 10; 
        ptr[1] = 20; 
        ptr[2] = 30; 
        for(int index = 0 ; index < 3 ; index++)
            cout<<ptr[index]<<endl; 
        cout<<"Value : "<<*ptr; 
        free(ptr); // to avoid memory leakage  
        ptr = NULL; // to avoid dangling pointer 
    }
    else 
      cout<<"Malloc failed"<<endl; 
    return 0;
}
int main2()
{   
    // void* malloc(size_t size); 
    int *ptr = (int*)malloc( 3 * sizeof(int)); 
    if(ptr!=NULL)
    {
        ptr[0] = 10; 
        ptr[1] = 20; 
        ptr[2] = 30; 
        for(int index = 0 ; index < 3 ; index++)
            cout<<ptr[index]<<endl; 
        cout<<"Value : "<<*ptr; 
        free(ptr); // to avoid memory leakage  
        ptr = NULL; // to avoid dangling pointer 
    }
    else 
      cout<<"Malloc failed"<<endl; 
    return 0;
}
int main1()
{   
    // void* malloc(size_t size); 
    int *ptr = (int*)malloc(sizeof(int)); 
    if(ptr!=NULL)
    {
        *ptr = 100; 
        cout<<"Value : "<<*ptr; 
        free(ptr); 
        ptr = NULL; 
    }
    else 
      cout<<"Malloc failed"<<endl; 
    return 0;
}
