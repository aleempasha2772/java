package com.example.java.google.day4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
	
	public static int[][] merge(int[][] intervals){
		
		if(intervals.length ==0) {
			return null;
		}
		
		if(intervals.length == 1) {
			return intervals;
		}
		
		Arrays.sort(intervals,(a,b)->Integer.compare(a[0], b[0]));
		List<int[]> list = new ArrayList<>();
		int[] newInterval = intervals[0];
		
		for(int[] interval:intervals) {
			if(interval[0] <= newInterval[1]) {
				newInterval[1] = Math.max(interval[1], newInterval[1]);
			}else {
				newInterval = interval;
				list.add(newInterval);
			}
		}
		
		return list.toArray(new int[list.size()][]);
		
	}
	
	public static void main(String[] args) {

	    int[][] intervals = {
	        {1, 3},
	        {2, 6},
	        {8, 10},
	        {15, 18}
	    };

	    int[][] result = merge(intervals);

	    System.out.println("Merged Intervals:");

	    for (int[] interval : result) {
	        System.out.println(
	            "[" + interval[0] + ", " + interval[1] + "]"
	        );
	    }
	}

}
