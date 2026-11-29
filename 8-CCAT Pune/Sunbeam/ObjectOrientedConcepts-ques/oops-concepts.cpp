/*
  # 7 C++ topics:
 - abstract classes, 
 - interfaces,
 - virtual classes, 
 - function overriding, 
 - early binding, 
 - late binding, and 
 - upcasting/downcasting
*/ 
#include <iostream>
using namespace std;

// 1. Abstract Class
class Animal {
public:
    virtual void sound() = 0; // Pure virtual function
    // virtual ~Animal() {} // Virtual destructor
};

class Dog : public Animal {
public:
    void sound() override { cout << "Woof!" << endl; }
};

// 2. Interface
class Speakable {
public:
    virtual void speak() = 0;
    virtual ~Speakable() {}
};

class Cat : public Speakable {
public:
    void speak() override { cout << "Meow!" << endl; }
};

// 3. Virtual Class (Virtual Function)
class Pet {
public:
    virtual void play() { cout << "Pet plays." << endl; }
};

class Puppy : public Pet {
public:
    void play() override { cout << "Puppy fetches ball!" << endl; }
};

// 4. Function Overriding (already shown in Dog’s sound() above)

// 5. Early Binding
class Creature {
public:
    void eat() { cout << "Creature eats." << endl; } // Non-virtual
};

class Tiger : public Creature {
public:
    void eat() { cout << "Tiger eats meat!" << endl; }
};

// 6. Late Binding (uses virtual function from Animal/Dog above)

// 7. Upcasting and Downcasting
int main() {
    // Abstract Class
    Dog dog;
    dog.sound(); // Output: Woof!

    // Interface
    Cat cat;
    cat.speak(); // Output: Meow!

    // Virtual Class
    Pet* pet = new Puppy();
    pet->play(); // Output: Puppy fetches ball!
    delete pet;

    // Early Binding
    Creature creature;
    Tiger tiger;
    creature.eat(); // Output: Creature eats.
    tiger.eat();    // Output: Tiger eats meat!

    // Late Binding
    Animal* animal = new Dog();
    animal->sound(); // Output: Woof!
    delete animal;

    // Upcasting and Downcasting
    Dog myDog;
    Animal* animalPtr = &myDog; // Upcasting (safe)
    animalPtr->sound(); // Output: Woof!

    Dog* dogPtr = dynamic_cast<Dog*>(animalPtr); // Downcasting
    if (dogPtr) dogPtr->sound(); // Output: Woof!

    return 0;
}