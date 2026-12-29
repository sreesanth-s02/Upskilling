class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        int min_index=-1;
        int min_size=Integer.MAX_VALUE;
        for(int i=0;i<capacity.length;i++){
            if(capacity[i]>=itemSize && capacity[i]<min_size){
                min_size=capacity[i];
                min_index=i;
            }
        }
        return min_index;
    }
}