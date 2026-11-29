package com.sunbeam.utils;
import com.sunbeam.Employee;

public interface Stack {
	int STACK_SIZE = 3;

    void push(Employee e);
    Employee pop();

}
