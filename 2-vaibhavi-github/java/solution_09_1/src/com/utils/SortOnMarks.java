package com.utils;

import java.util.Comparator;

import com.student.Student;

public class SortOnMarks implements Comparator<Student>{
	@Override
	public int compare(Student o1, Student o2) {
		return Double.compare(o1.getMarks(), o2.getMarks());
	}
}
