#include <stdio.h>
#include <string.h>

struct Student
{
    int id;
    double marks;
    char name[30];
};

int main() {
    printf("hello!\n");

    // Declare structure variables
    struct Student s1, s2;

    // Assign values to s1
    s1.id = 100;

    // Assign values to s2 (individual assignments)
    s2.id = 111;
    strcpy(s2.name, "Raju");

    // Print initial values
    printf("Initial values:\n");
    printf("s1.id: %d\ns2.id: %d\ns2.name: %s\n", s1.id, s2.id, s2.name);

    // Reassign s2 using compound literal
    s2 = (struct Student){100, 98.63, "Raju"};

    // Print updated values
    printf("Updated values (after compound literal assignment):\n");
    printf("s1.id: %d\ns2.id: %d\ns2.marks: %.2f\ns2.name: %s\n", s1.id, s2.id, s2.marks, s2.name);

    return 0;
}