package com.collections;

import java.util.ArrayList;
import java.util.Collection;

// converting the collection into  an Array
public class TestCollectionsDemo6 {

	public static void main(String[] args) {
//		Collection<String> cities = new ArrayList<>();
//
//		cities.add("Hyderabad");
//		cities.add("Bangalore");
//		cities.add("Chennai");
//		cities.add("Mumbai");
//		cities.add("Delhi");
//
//		Object[] obj = cities.toArray();
//		for (Object o : obj) {
//			System.out.println(o);
//		}

		System.out.println("*********In String array***********");

		Collection<String> languages = new ArrayList<>();

		languages.add("Java");
		languages.add("Python");
		languages.add("C");
		languages.add("C++");
		languages.add("JavaScript");

		String[] strList = languages.toArray(new String[languages.size()]);
		for (String s : strList) {
			System.out.println(s);

		}
	}

}
