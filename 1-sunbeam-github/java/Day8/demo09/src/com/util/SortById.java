package com.util;

import java.util.Comparator;

import com.domain.Employee;

public class SortById implements Comparator<Employee> {

	@Override
	public int compare(Employee x, Employee y) {
		int diff = x.getId() - y.getId(); 
		return diff; 
	}

}
