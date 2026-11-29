#include <iostream>

using namespace std;
int main()
{
    int **ptr = (int **)calloc(4, sizeof(int *));
    if (ptr != NULL)
    {
        // ptr[0] = (int*)calloc( 3 , sizeof(int)) ;
        // ptr[1] = (int*)calloc( 3 , sizeof(int)) ;
        // ptr[2] = (int*)calloc( 3 , sizeof(int)) ;
        // ptr[3] = (int*)calloc( 3 , sizeof(int)) ;
        for (int index = 0; index < 4; index++)
            ptr[index] = (int *)calloc(3, sizeof(int));
        
        for(int row = 0 ; row < 4 ; row++)
        {
            for(int col = 0 ; col < 3 ; col++)
            {
                cout<<"ptr["<<row<<"]["<<col<<"]"<<" ";  
                cin>>ptr[row][col]; 
            }
        }
        for(int row = 0 ; row < 4 ; row++)
        {
            for(int col = 0 ; col < 3 ; col++)
            {
                cout<<ptr[row][col]<<" "; 
            }
            cout<<endl; 
        }
        for (int index = 0; index < 4; index++)
           free(ptr[index]); 
        free(ptr); 
        ptr = NULL; 
    }
    else 
      cout<<"calloc failed"<<endl; 
    return 0;
}
