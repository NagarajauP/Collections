package com.collections;

import java.util.Stack;

/// Write a Java program that uses the Stack class to simulate an undo
/// operation. Push each entered word onto the stack, then remove the most
/// recently entered word using pop(). Display the remaining words.
///  Input Words:Java, SQL, HTML Undo: 
/// Output : [Java, SQL]

public class TestStackDemo2 {

	public static void main(String[] args) {
		Stack<String> undo = new Stack<>();
		undo.push("java");
		undo.push("SQL");
		undo.push("HTML");
		System.out.println(undo);
		
		undo.pop();
		System.out.println(undo);
		
	}

}
