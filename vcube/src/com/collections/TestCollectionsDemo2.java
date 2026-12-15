package com.collections;

import java.util.Collection;
import java.util.ArrayList;

public class TestCollectionsDemo2 {

	public static void main(String[] args) {
		Collection<String> veg = new ArrayList<>();
		veg.add("1. Paneer Butter Masala");
		veg.add("2. Aloo Curry");
		veg.add("3. Palak Paneer");
		veg.add("4. Mushroom Masala");

		Collection<String> nonveg = new ArrayList<>();
		nonveg.add("5. Chicken Curry");
		nonveg.add("6. Mutton Curry");
		nonveg.add("7. Fish Curry");
		nonveg.add("8. Prawns Curry");
		System.out.println(nonveg.contains("chicken 65"));

		Collection<String> menu = new ArrayList<>();
		
//		it is the method called clear
//		nonveg.clear();
		
//		it is method called addAll
		menu.addAll(veg);
		menu.addAll(nonveg);
		nonveg.clear();
		System.out.println(menu);
//		it checks the boolean functions 
		System.out.println(menu.containsAll(veg));

	}

}
