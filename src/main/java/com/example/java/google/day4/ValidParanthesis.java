package com.example.java.google.day4;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ValidParanthesis {
	
	public static boolean isValid(String s) {
		if(s.length() == 0) {
			return true;
		}
		
		if(s.length() == 1) {
			return false;
		}
		
		Stack<Character> stack = new Stack<>();
		Map<Character,Character> map = new HashMap<>();
		
		map.put(')', '(');
		map.put('}', '{');
		map.put(']', '[');
		for(Character c : s.toCharArray()) {
			if(map.containsKey(c)) {
				if(!stack.isEmpty() && stack.peek() == map.get(c)) {
					stack.pop();
				}else {
					return false;
				}
			}
			else {
				stack.push(c);
			}
		}
		
		return stack.isEmpty();
	}
	
	public static void main(String[] args) {

	    String s = "([{}])";

	    // Initialize the bracket mapping
	    // Closing bracket -> Opening bracket
	    // Note: This map must also be initialized inside isValid()

	    System.out.println("Is Valid: " + isValid(s));
	}

}
