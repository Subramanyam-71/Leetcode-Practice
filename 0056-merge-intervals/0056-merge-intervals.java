class Solution {
    public int[][] merge(int[][] intervals) {
         int n=intervals.length;
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> result=new ArrayList<>();

        for(int i=0;i<n;i++){
            if(result.isEmpty()||intervals[i][0]>result.get(result.size()-1)[1]){
                result.add(intervals[i]);
            }
            else{
                int[] last=result.get(result.size()-1);

                last[1]=Math.max(last[1],intervals[i][1]);
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}