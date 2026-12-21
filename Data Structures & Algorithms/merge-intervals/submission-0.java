class Solution {
    public int[][] merge(int[][] intervals) {
         Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        List<int[]> res =  new ArrayList<>();
        int i = 0;
        int start = 0;
        int end = 0;
        while( i < intervals.length)
        {
            start = intervals[i][0];
            end = intervals[i][1];
            while(i + 1 < intervals.length && intervals[i + 1][0] <= end)
            {
                end = Math.max(intervals[i + 1][1],end);
                i++;
            }

            res.add(new int[]{start, end});
            i++;
        }
        
        return res.toArray(new int[res.size()][]);
    }
}
