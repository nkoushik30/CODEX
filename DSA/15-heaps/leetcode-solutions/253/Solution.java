import java.util.*;
public final class Solution {
public int minMeetingRooms(int[][] intervals){List<Meeting> meetings=new ArrayList<>();for(int[] interval:intervals){if(interval.length!=2)throw new IllegalArgumentException("two endpoints required");meetings.add(new Meeting(interval[0],interval[1]));}return meetingRooms(meetings);}
private record Meeting(long start,long end) { }
    public static int meetingRooms(List<Meeting> input){
        List<Meeting> meetings=new ArrayList<>(input);for(Meeting meeting:meetings)if(meeting.start()>=meeting.end())throw new IllegalArgumentException("empty/reversed meeting");meetings.sort(Comparator.comparingLong(Meeting::start).thenComparingLong(Meeting::end));PriorityQueue<Long> ends=new PriorityQueue<>();int rooms=0;
        for(Meeting meeting:meetings){while(!ends.isEmpty()&&ends.element()<=meeting.start())ends.remove();ends.add(meeting.end());rooms=Math.max(rooms,ends.size());}return rooms;
    }
}
