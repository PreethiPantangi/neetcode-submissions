class Solution {
    public int[][] merge(int[][] intervals) {
        
        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);

        for(int i = 0; i < intervals.length; i++) {

            int[] interval = intervals[i];
            int currentStart = interval[0];
            int currentEnd = interval[1];

            int[] prevInterval = result.get(result.size() - 1);
            int prevStart = prevInterval[0];
            int prevEnd = prevInterval[1];

            if(currentStart <= prevEnd) {
                prevInterval[1] = Math.max(currentEnd, prevEnd);
            } else {
                result.add(interval);
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
