#include<iostream>
using namespace std;

class Parent{
    public:
    void sleep(){
        cout<<"sleep"<<endl;
    }
};
class Child: public Parent{
    public:
    void gotoschool(){
        cout<<"goto school"<<endl;
    }
};

int main(){
    Parent parent; //obj of parent
    Child child; //obj of child

    // upcast:implicit typecast allowed
    Parent * parent_ptr = &child;

    parent_ptr->sleep();
    
    // Child * pchild = &parent;
    //a value of type "Parent *" cannot be used to initialize an entity of type "Child *"

}
