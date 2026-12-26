package com.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class TestListDemo2 {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList<>();

		num.add(16);
		num.add(12);
		num.add(14);
		num.add(15);
		num.add(20);
		num.add(21);
		num.add(22);
		num.add(23);
		System.out.println(num);
		System.out.println("--------------------------");

		List<Integer> numsub = num.subList(2, 5);
		System.out.println(numsub);
		numsub.add(223);
		numsub.add(121);
		
		num.sort(Comparator.naturalOrder());
		System.out.println(num);
		System.out.println("-------------------------------");

		Iterator<Integer> itr = num.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			
		}

	}

}
