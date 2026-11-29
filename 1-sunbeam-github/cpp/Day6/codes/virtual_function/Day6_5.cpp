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
        Book *book; 
        Tape *tape; 
        switch (choice)
        {
        case 1: 
            book = new Book( ); 
            book->acceptRecord( ); 
            book->printRecord( ); 
            break;
        case 2: 
            tape = new Tape( ); 
            tape->acceptRecord( ); 
            tape->printRecord( ); 
        }
        delete book; 
        delete tape; 
        book = nullptr; 
        tape = nullptr; 
    }
    return 0;
}

