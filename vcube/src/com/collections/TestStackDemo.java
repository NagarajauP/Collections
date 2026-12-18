package com.collections;

import java.util.Scanner;
import java.util.Stack;

/**
 * 1. Take a String as input. 2. Create a Stack to store opening brackets. 3.
 * Read the String character by character. 4. Whenever you find an opening
 * bracket (, {, or [, push it into the Stack. 5. Whenever you find a closing
 * bracket ), }, or ], check whether the top opening bracket matches it. 6. If
 * it matches, pop the opening bracket. 7. If it doesn't match, the String is
 * invalid. 8. After checking all characters, if the Stack is empty, print true;
 * otherwise, print false.
 */
public class TestStackDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Elements");
		String str = sc.next();
		Stack<Character> bracket = new Stack<>();

		boolean isValid = true;
		for (int i = 0; i < str.length(); i++) {

			char chr = str.charAt(i);
			/// OPENING BRACKET
			if (chr == '(' || chr == '[' || chr == '{') {

				bracket.push(chr);
				
			} 
			
			
			else if (chr == ')' && bracket.peek() == '(') {
				bracket.pop();

			} else if (chr == ']' && bracket.peek() == '[') {
				bracket.pop();

			} else if (chr == '}' && bracket.peek() == '{') {
				bracket.pop();

			} else {

				isValid = false;
				break;
			}

		}

		if (!bracket.isEmpty()) {
			isValid = false;
		}

		System.out.println(isValid);

		sc.close();
	}

}