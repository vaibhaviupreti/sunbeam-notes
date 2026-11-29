#include<iostream> 
#include<map>
using namespace std; 
int main()
{
    map<int ,string> m1; 

    m1[301] = "Rohan"; 
    m1[200] = "Pratik"; 
    m1[150] = "Omkar"; 
    m1[255] = "Ketan"; 

    //cout<<"Value : "<<m1.at(301)<<endl; 

    m1[255] = "Nilesh";
    //cout<<"Value : "<<m1.at(255)<<endl; 

    for( map<int ,string> :: iterator itr = m1.begin() ; itr!=m1.end() ; itr++)
    {
        cout<<itr->first<<"--"<<itr->second<<endl; 
    }
    return 0;
}
