package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionsDemo5 {

	public static void main(String[] args) {
		Collection<String> mname = new ArrayList<>();

		mname.add("iQOO");
		mname.add("Samsung");
		mname.add("Vivo");
		mname.add("OnePlus");
		mname.add("Apple");
		mname.remove("OnePluse");

		System.out.println(mname);
		Collection<String> cities = new ArrayList<>();

		cities.add("Hyderabad");
		cities.add("Bangalore");
		cities.add("Chennai");
		cities.add("Mumbai");
		cities.add("Delhi");

		Collection<String> col = new ArrayList<>();
		col.addAll(mname);
		col.addAll(cities);
		System.out.println(col);

	}

}
