#include<fstream>
#include<iostream>
using namespace std; 
void write( void )
{
    ofstream fout("file1.txt",ios::app); // append mode 
    fout<<"DMC"<<endl; 
    fout.close( ); 
}
void read( void )
{
    ifstream fin("file1.txt"); 
    string line; 
    while(getline(fin , line))
    {
        cout<<line; 
    }
    fin.close( ); 
}
int main()
{
    //write( ); 
    read( ); 
    return 0;
}
