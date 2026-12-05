class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int []> res=new ArrayList<>();
        int newSt=newInterval[0];
        int newEnd=newInterval[1];
        for(int[] interval : intervals){
            int currSt=interval[0];
            int currEnd=interval[1];
            if(currEnd<newSt){
                res.add(new int[]{currSt,currEnd});
            }
            else if(currSt>newEnd){
                 res.add(new int[]{newSt, newEnd});
                newSt = currSt;
                newEnd = currEnd;

                
            }
            else{
                newSt=Math.min(currSt,newSt);
                newEnd=Math.max(currEnd,newEnd);
                
            }
            
        }
        res.add(new int[]{newSt,newEnd});

        return res.toArray(new int[res.size()][]);
    }
}