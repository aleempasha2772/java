package com.example.java.google.day4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {
	
	public static int[] topKFrequent(int[] nums,int k) {
		if(nums.length == 0) {
			return null;
		}
		
		Map<Integer,Integer> map = new HashMap<>();
		List<Integer>[] list = new List[nums.length+1];
		
		for(int i=0;i<nums.length;i++) {
			map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
		}
		
		for(int num : map.keySet()) {
			int freq = map.get(num);
			
			if(list[freq] == null) {
				list[freq] = new ArrayList<>();
			}
			
			list[freq].add(num);
			
		}
		
		int[] result = new int[k];
		int counter = 0;
		for(int freq=  nums.length ; freq >= 1 && counter<k; freq--) {
			if(list[freq] != null) {
				for(int num: list[freq]) {
					result[counter++] = num;
					if(counter == k) {
						break;
					}
				}
			}
		}
		
		return result;
	}
	
	
	public static void main(String[] args) {

	    int[] nums = {1, 1, 1, 2, 2, 3};
	    int k = 2;

	    int[] result = topKFrequent(nums, k);

	    System.out.println("Top " + k + " Frequent Elements:");

	    for (int num : result) {
	        System.out.print(num + " ");
	    }
	}

}
