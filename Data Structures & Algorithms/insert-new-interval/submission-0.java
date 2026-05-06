class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        // add interval
        List<int[]> list = new ArrayList<>(Arrays.asList(intervals));
        list.add(newInterval);

        // sort interval
        list.sort((x,y) -> x[0] - y[0]);

        List<int[]> res = new ArrayList<>();

        // merge interval

        int start1 = list.get(0)[0];
        int end1 = list.get(0)[1];

        for(int i = 1; i<list.size(); i++){
            int start2 = list.get(i)[0];
            int end2 = list.get(i)[1];

            if(end1 >= start2){
                end1 = Math.max(end1, end2);
                continue;
            }
            res.add(new int[]{start1, end1});
             start1 = start2;
             end1 = end2;
        }
        res.add(new int []{start1, end1});

        return res.toArray(new int[res.size()][]);
    }
}
