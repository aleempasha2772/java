package com.example.java.google.day4;

import java.util.HashMap;
import java.util.Map;

public class subarraySumEqualsK {
	
	public static int subarraySum(int[] nums, int k) {
		if(nums.length == 0) {
			return 0;
		}
		
		if(nums.length == 1) {
			return 1;
		}
		
		Map<Integer,Integer> map = new HashMap<>();
		int result =0;
		int currSum = 0;
		
		for(int i=0;i< nums.length; i++) {
			currSum += nums[i];
			if (currSum == k) {
			    result++;
			}
			
			if(map.containsKey(currSum-k)) {
				result += map.get(currSum-k);
			}
			
			map.put(currSum, map.getOrDefault(currSum, 0)+1);
		}
		
		return result;
		
	}

	public static void main(String[] args) {

	    int[] nums = {2, -1, 1, 2};
	    int k = 2;

	    int result = subarraySum(nums, k);

	    System.out.println("Number of subarrays: " + result);
	}
}
