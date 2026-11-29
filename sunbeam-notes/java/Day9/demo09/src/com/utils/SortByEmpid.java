package com.utils;

import java.util.Comparator;

import com.domain.Employee;

public class SortByEmpid implements Comparator<Employee> {

	@Override
	public int compare(Employee x, Employee y) {
		return x.getEmpid() - y.getEmpid(); 
	}

}
