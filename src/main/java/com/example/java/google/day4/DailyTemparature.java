package com.example.java.google.day4;

import java.util.Stack;

public class DailyTemparature {
	
	public static int[] temparatures(int[] temparatures) {
		int n = temparatures.length;
		Stack<Integer> stack = new Stack<>();
		int[] arr = new int[n];
		
		for(int i=n-1;i>=0;i--) {
			while(!stack.isEmpty() && temparatures[i] >= temparatures[stack.peek()]) {
				stack.pop();
			}
			
			if(!stack.isEmpty()) {
				arr[i] = stack.peek() - i;
			}
			
			stack.push(i);
		}
		
		return arr;
		
	}
	
	public static void main(String[] args) {

	    int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};

	    int[] result = temparatures(temperatures);

	    System.out.println(java.util.Arrays.toString(result));
	}

}
