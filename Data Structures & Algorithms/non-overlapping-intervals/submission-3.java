class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));
        int end = intervals[0][1];
        int count = 0;

        if(n <= 1){
            return 0;
        }

        int i=1;

        while(i<n){
            if(intervals[i][0] < end){
                end = Math.min(end,intervals[i][1]);
                count++;

            }
            else{
                end = intervals[i][1];
            }
            i++;
            
        }

        return count;   
    }
}
