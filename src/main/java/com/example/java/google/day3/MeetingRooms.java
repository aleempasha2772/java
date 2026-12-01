
package com.example.java.google.day3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Interval {

    public int start, end;

    public Interval(int start, int end) {
        this.start = start;
        this.end = end;
    }
}

public class MeetingRooms {

    public static boolean canAttendMeetings(List<Interval> intervals) {

        if (intervals.isEmpty()) {
            return true;
        }

        Collections.sort(intervals,
            Comparator.comparingInt(i -> i.start));

        for (int i = 1; i < intervals.size(); i++) {

            Interval n1 = intervals.get(i - 1);
            Interval n2 = intervals.get(i);

            if (n1.end > n2.start) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        List<Interval> intervals = new ArrayList<>();

        intervals.add(new Interval(0, 10));
        intervals.add(new Interval(11, 15));
        intervals.add(new Interval(16, 20));

        boolean result = canAttendMeetings(intervals);

        System.out.println("Can attend all meetings: " + result);
    }
}
