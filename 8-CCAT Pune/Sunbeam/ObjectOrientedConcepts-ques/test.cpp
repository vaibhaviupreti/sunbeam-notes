#include<iostream>
using namespace std;
int x=100;//global
void display();
void display(){
    cout<<"inside display"<<endl; 
    cout<<"inside display"<<this.x; //should be non static member fn
}
int main(){
    display();
}

