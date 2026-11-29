package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Program {

	public static void main1(String[] args) {
		// Fail-Fast iterator
		List<Integer> list = new ArrayList<>();
		Collections.addAll(list, 10, 20, 30, 40, 50);

		Iterator<Integer> trav = list.iterator();
		while (trav.hasNext()) {
			Integer ele = trav.next();
			System.out.println(ele);
			if (ele == 20)
				list.add(100);
		}

	}

	public static void main2(String[] args) {
		// Fail-safe iterator -- CopyOnWriteArrayList
		List<Integer> list = new CopyOnWriteArrayList<>();
		Collections.addAll(list, 11, 22, 33, 44, 55);
		Iterator<Integer> trav = list.iterator();
		while (trav.hasNext()) {
			Integer ele = trav.next();
			System.out.println(ele);
			if (ele == 22)
				list.add(100);
		}
		System.out.println();
		trav = list.iterator();
		while (trav.hasNext()) {
			Integer ele = trav.next();
			System.out.println(ele);

		}
	}

}
