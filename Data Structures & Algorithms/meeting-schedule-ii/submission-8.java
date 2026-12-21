/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        if(intervals.isEmpty())
            return 0;
            intervals.sort((a,b) -> Integer.compare(a.start, b.start));
        heap.offer(intervals.get(0).end);
        for(int i = 1 ; i < intervals.size(); i++)
        {
            if(heap.peek() <= intervals.get(i).start)
            {
                heap.poll();
            }
           heap.offer(intervals.get(i).end);
        }
        
        return heap.size();
    }
}
