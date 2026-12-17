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
        int n = intervals.size();

        if(n == 0) return 0;

        intervals.sort(Comparator.comparingInt(a -> a.start));

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        pq.offer(intervals.get(0).end);

        for(int i=1;i<n;i++){
            Interval curr = intervals.get(i);

            if(curr.start >= pq.peek()){
                pq.poll();
            }
            pq.offer(curr.end);
        }
        return pq.size();
    }
}
