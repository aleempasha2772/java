package com.example.java.google.day1;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicates {
	
	public static boolean hasDuplicate(int[] nums) {
		if(nums.length == 0) {
			return false;
		}
		
		Set<Integer> set = new HashSet<>();
		
		for(int i=0;i<nums.length;i++) {
			if(set.contains(nums[i])) {
				return true;
			}
			set.add(nums[i]);
		}
		return false;
	}
	
	public static void main(String[] args) {
		int[] arr = {1,2,3,3};
		
	boolean result = hasDuplicate(arr);
	System.out.print(result);
	
	}

}
