package com.example.java.google.day4;

import java.util.HashMap;
import java.util.Map;

public class findmissingNumber {
	
	public static int missingNumber(int[] nums) {
		
		int n = nums.length;
		int expectedSum = n*(n+1)/2;
		int actualSum = 0;
		for(int i=0;i<n;i++) {
			actualSum += nums[i];
		}
		return expectedSum - actualSum;
	}
	
	public static void main(String[] args) {

        int[] nums = {3, 0, 1};

        System.out.println(missingNumber(nums));
    }

}
