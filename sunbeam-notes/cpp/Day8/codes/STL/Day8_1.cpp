#include<iostream> 
#include<vector> 
using namespace std;

int main()
{
    vector<int> v1; 
    v1.push_back(10); 
    v1.push_back(20); // elements are added at the end 
    v1.push_back(30); 
    v1.push_back(40); 

    cout<<"size : "<<v1.size( )<<endl; 
    cout<<"capacity : "<<v1.capacity()<<endl; //4 

    v1.push_back(50); 
    cout<<"capacity : "<<v1.capacity()<<endl; //8
    
    v1.pop_back( ); // removes last element --- 50 

    v1.erase(v1.begin() + 2); 

    // for(int i = 0 ; i < v1.size( ) ; i++)
    //     cout<<v1[i]<<endl; 
    
    for(vector<int> :: iterator itr = v1.begin() ; itr!=v1.end() ; itr++)
        cout<<*itr<<endl;  
    return 0;
}
