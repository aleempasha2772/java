package com.example.java.google.day2;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {
	
	public static int LongestSubstringSolution(String s) {
		
		Set<Character> set = new HashSet<>();
		int left = 0;
		int maxLength = 0;
		
		for(int i=0;i<s.length();i++) {
			while(set.contains(s.charAt(i))) {
				set.remove(s.charAt(left));
				left++;
			}
			set.add(s.charAt(i));
			maxLength = Math.max(maxLength, i-left+1);	
		}
		return maxLength;
	}
	
	
	public static void main(String[] args) {
		String s = "zxyzxyz";
		int result = LongestSubstringSolution(s);
		
		System.out.print(result);
	}

}
