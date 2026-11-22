package com.example.java.google.day2;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class SlidingWindowMaximum {
	
	public static int[] SlidingWindowMaximumSolution(int[] nums, int k) {
		
		if(nums.length == 0) {
			return null;
		}
		List<Integer> result = new ArrayList<>();
		for(int i=0;i<=nums.length -k;i++) {
			int start = i;
			int end = i+k-1;
            List<Integer> list = new ArrayList<>();

			while(start<=end) {
				list.add(nums[start]);
				 start++;
			}
			int max = Collections.max(list);

            result.add(max);
		}
		
		int[] arr = result.stream()
                .mapToInt(Integer::intValue)
                .toArray();
		return arr;
	}
	
	public static int[] SlidingWindowMaximumSolution2(int[] nums, int k) {
		
		if(nums.length == 0) {
			return null;
		}
		int n = nums.length;
		Deque<Integer> deque = new ArrayDeque<>();
		int[] result = new int[n-k+1];
		for(int i=0;i<k;i++) {
			while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
				deque.pollLast();
			}
			deque.offerLast(i);
		}
		result[0] = nums[deque.peekFirst()];
		for(int i=k;i<n;i++) {
			if(deque.peekFirst() <= i-k) {
				deque.pollFirst();
			}
			while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
				deque.pollLast();
			}
			deque.offerLast(i);
			
			result[i-k+1] = nums[deque.peekFirst()];
		}
		return result;
		
	}
	
	
	public static void main(String[] args) {
		int[] nums = {1,2,1,0,4,2,6};
		int k = 3;
		int[] arr = SlidingWindowMaximumSolution2(nums,k);
		System.out.println(Arrays.toString(arr));
	}

}
