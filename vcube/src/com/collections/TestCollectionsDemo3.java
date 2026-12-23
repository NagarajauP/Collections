package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionsDemo3 {

	public static void main(String[] args) {
		Collection<String> c = new ArrayList<>();
		c.add("R");
		c.add("a");

		Collection<String> c1 = new ArrayList<>();
		c1.add("R");
		c1.add("a");
		System.out.println(c.hashCode());
		System.out.println(c.equals(c1));

		Collection<String> name = new ArrayList<>();
		name.add("A");
		name.add("B");
		if (name.isEmpty()) {
			System.out.println("The Collection  of arry is empty");
		}
		
		System.out.println(name);
	}

}
