package programs.intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * LeetCode 252: Meeting Rooms
 * Given an array of meeting time intervals where intervals[i] = [starti, endi],
 * determine if a person could attend all meetings.
 */
public class MeetingRooms {

    public boolean canAttendMeetings(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return true;
        }
        
        // Sort by start time
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false;
            }
        }
        
        return true;
    }

    public static void main(String[] args) {
        MeetingRooms solution = new MeetingRooms();
        
        // Test cases
        System.out.println("Can attend [[0,30],[5,10],[15,20]]: " + 
            solution.canAttendMeetings(new int[][]{{0, 30}, {5, 10}, {15, 20}})); // false
        System.out.println("Can attend [[7,10],[2,4]]: " + 
            solution.canAttendMeetings(new int[][]{{7, 10}, {2, 4}})); // true
    }
}
