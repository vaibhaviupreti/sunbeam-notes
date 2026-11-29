#include <iostream>

using namespace std;
class Shape
{
protected:
    float area;

public:
    virtual void acceptRecord(void) = 0;
    virtual void calculateArea(void) = 0;
    void printRecord(void)
    {
        cout << "Area : " << area << endl;
    }
};
class Rectangle : public Shape
{
private:
    float length;
    float breadth;

public:
    void acceptRecord(void)
    {
        cout << "Length : ";
        cin >> length;
        cout << "Breadth : ";
        cin >> breadth;
    }
    void calculateArea(void)
    {
        this->area = this->length * this->breadth;
    }
    void printRecord(void)
    {
        cout << "Area : " << area << endl;
    }
};
class Math
{
public:
    const static float PI;
    //                      3.0          2
    static float pow(float base, int index)
    {
        float result = 1.0;
        for (int count = 1; count <= index; count++)
        {
            result = result * base;
        }
        return result;
    }
};
const float Math ::PI = 3.142;
class Circle : public Shape
{
private:
    float radius;

public:
    void acceptRecord(void)
    {
        cout << "Radius : ";
        cin >> radius; // 3.0
    }
    void calculateArea(void)
    {
        this->area = Math::PI * Math::pow(this->radius, 2);
    }
    void printRecord(void)
    {
        cout << "Area : " << area << endl;
    }
};
//Factory Method Pattern (simple form).
class ShapeFactory
{
public:
    static Shape* getInstance( int choice)
    {
        Shape *shape = NULL; 
        switch (choice)
        {
        case 1:
            shape = new Rectangle(); // upcasting
            break;
        case 2:
            shape = new Circle(); // upcasting
            break; 
        }
        return shape; 
    }
    static int menulist(void)
    {
        int choice;
        cout << "0.Exit" << endl;
        cout << "1.Rectangle" << endl;
        cout << "2.Circle" << endl;
        cout << "Enter the choice : ";
        cin >> choice;
        return choice;
    }
};

int main()
{
    int choice;
    while((choice = ShapeFactory::menulist())!=0)
    {
        Shape *shape =ShapeFactory::getInstance(choice); 
        if(shape!=NULL)
        {
            shape->acceptRecord( ); 
            shape->calculateArea( ); 
            shape->printRecord( ); 
        }
        delete shape; 
        shape = NULL; 
    }
    return 0;
}
