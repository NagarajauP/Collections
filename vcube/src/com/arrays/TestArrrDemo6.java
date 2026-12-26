package com.arrays;

import java.util.Scanner;

public class TestArrrDemo6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";
		do {
			System.out.println("Enter the element to search");
			int[] number = { 1, 2, 3, 4, 5, 4, 2, 4, 5, 3, 39, -4, 56, 66, 75 };
			int key = sc.nextInt();
			boolean status = false;
			for (int i = 0; i < number.length; i++) {
				if (number[i] == key) {
					status = true;
					System.out.println("the given nuber index :" + i);
				}
			}
			if (!status) {
				System.out.println("the given number is not founded");
			}
			System.out.println("Do you want check again than click y fo yes and n for no");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));
	}

}
