package com.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList<>();
		num.add(20);
		num.add(22);
		num.add(1, 23);
		num.add(16);
		num.add(0, 12);
		num.add(4, 14);
		num.add(15);
		num.add(24);

		num.set(3, 21);
		num.remove(num.indexOf(14));

		for (int i = 0; i < num.size(); i++) {
			System.out.println(num.get(i));

		}
		num.sort(Comparator.naturalOrder());
		System.out.println(num);

		System.out.println("**************************");

		num.sort(Comparator.reverseOrder());
		System.out.println(num);
	}

}
