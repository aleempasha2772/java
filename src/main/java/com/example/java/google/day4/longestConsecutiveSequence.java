package com.example.java.google.day4;

import java.util.HashMap;
import java.util.Map;

public class longestConsecutiveSequence {
	
	public static int longestConsecutive(int[] nums) {
		int n = nums.length;
		if(nums.length == 0) {
			return 0;
		}
		if(nums.length == 1) {
			return 1;
		}
		
		Map<Integer,Boolean> map = new HashMap<>();
		for(int i=0;i<n;i++) {
			map.put(nums[i], Boolean.FALSE);
		}
		
		int maxLenght = 0;
		
		for(int i=0;i<n;i++) {
			int currentLength = 1;
			int nextNumber = nums[i]+1;
			while(map.containsKey(nextNumber) && map.get(nextNumber) == Boolean.FALSE ) {
				currentLength++;
				map.put(nextNumber, Boolean.TRUE);
				nextNumber++;
			}
			
			int previousNumber = nums[i]-1;
			while(map.containsKey(previousNumber) && !map.get(previousNumber)) {
				currentLength++;
				map.put(previousNumber, Boolean.TRUE);
				previousNumber--;
			}
			
			maxLenght = Math.max(maxLenght, currentLength);
		}
		return maxLenght;
	}

	
	public static void main(String[] args) {

	    int[] nums = {100, 4, 200, 1, 3, 2};

	    int result = longestConsecutive(nums);

	    System.out.println("Longest Consecutive Sequence: " + result);
	}
}
