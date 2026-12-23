package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionsDemo4 {

	public static void main(String[] args) {

		Collection<Integer> c = new ArrayList<>();
		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		
		System.out.println(c);
		System.out.println("***********************************");
		Iterator<Integer> itr = c.iterator();
		
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
