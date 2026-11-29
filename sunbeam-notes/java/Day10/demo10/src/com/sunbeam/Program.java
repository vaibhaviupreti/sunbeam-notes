package com.sunbeam;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Program {
	public static void getKeys(Map<Integer, String> map) {
		Set<Integer> keys = map.keySet(); // keys 
		for(Integer key : keys) {
			System.out.println(key);
		}
	}
	public static void getValues(Map<Integer, String> map) {
		Collection<String> value = map.values(); 
		for(String v : value) {
			System.out.println(v);
		}
	}
	public static void getKeyValuePair(Map<Integer, String> map) {
		Set<Entry<Integer, String>> entSet = map.entrySet(); 
		for (Entry<Integer, String> en : entSet) {
			Integer keys = en.getKey(); 
			String values = en.getValue(); 
			System.out.println(keys + " " + values);
		}
	}
	public static void getValueByKey(Map<Integer, String> map) {
		Set<Integer> keys = map.keySet(); 
		for(Integer key : keys) {
			String value = map.get(key); 
			System.out.println(value);
		}
	}
	public static void removeEntry(Map<Integer, String> map) {
		Integer key = new Integer(150); 
		if(map.containsKey(key)) {
			String value = map.remove(key); 
			System.out.println(value + " is removed");
		}
	}
	public static void main(String[] args) {
		Map<Integer,String> map = new HashMap<>(); 
		map.put(300, "DAC"); 
		map.put(240, "DMC"); 
		map.put(500, "DBDA"); 
		map.put(133, "DTISS");
		map.put(150, "DBDA");
		//Program.getKeys(map);
		//Program.getValues(map);
		//Program.getKeyValuePair(map);
		//Program.getValueByKey(map);
		  Program.removeEntry(map);

	}

}
