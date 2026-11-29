#include<iostream> 

using namespace std; 

class Product 
{
    private: 
    string title; 
    float price;
    public: 
    Product( void ) : title( " ") , price(0)
    {   }
    void acceptRecord( void )
    {
        cout<<"Title : "; 
        cin>>title; 
        cout<<"Price : "; 
        cin>>price; 
    }
    void printRecord( void )
    {
        cout<<"Title : "<<title<<endl; 
        cout<<"Price : "<<price<<endl;
    }

}; 
class Book : public Product
{
    private: 
    string title; 
    float price; 
    int pageCount; 
    public: 
    Book( void ) : title( " ") , price(0.0) , pageCount(0)
    {   }
    void acceptRecord( void )
    {
        Product::acceptRecord( ); 
        cout<<"PageCount : "; 
        cin>>pageCount; 
    }
    void printRecord( void )
    {
        Product::printRecord( ); 
        cout<<"pageCount : "<<pageCount<<endl; 
    }
}; 
class Tape : public Product
{
    private: 
    string title; 
    float price; 
    int playTime; 
    public: 
    Tape( void ) : title( " ") , price(0.0) , playTime(0)
    {   }
    void acceptRecord( void )
    {
        Product::acceptRecord( ); 
        cout<<"playTime : "; 
        cin>>playTime; 
    }
    void printRecord( void )
    {
        Product::printRecord( ); 
        cout<<"playTime : "<<playTime<<endl; 
    }
};
int menulist( void )
{
    int choice; 
    cout<<"--------------"<<endl; 
    cout<<"0.Exit"<<endl; 
    cout<<"1.Book"<<endl; 
    cout<<"2.Tape"<<endl;
    cout<<"Enter the choice : "; 
    cin>>choice; 
    return choice;  
}

int main()
{
    int choice; 
    while((choice = ::menulist())!=0)
    {
        Product *ptr = NULL; 
        switch (choice)
        {
        case 1: 
            ptr = new Book( ); // upcasting 
            ptr->acceptRecord( ); 
            ptr->printRecord( ); 
            break;
        case 2: 
            ptr = new Tape( );  //upcasting 
            ptr->acceptRecord( ); 
            ptr->printRecord( ); 
        }
        delete ptr; 
        ptr = NULL; 
    }
    return 0;
}

