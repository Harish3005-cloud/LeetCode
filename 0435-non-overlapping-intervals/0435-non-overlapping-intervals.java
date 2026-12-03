class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[1],b[1]));
        int rem =0;
        int prevEnd=intervals[0][1];
        int n=intervals.length;
        for(int i=1;i<n;i++){
            int currSt=intervals[i][0];
            int currEnd=intervals[i][1];
            if(currSt<prevEnd){
                rem++;
            }
            else{
                prevEnd=currEnd;
            }
        }
        return rem++;
    }
}