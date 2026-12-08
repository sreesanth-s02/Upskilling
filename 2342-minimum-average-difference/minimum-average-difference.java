class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalsum=0;
        for(int i=0;i<nums.length;i++){
            totalsum+=nums[i];
        }
        long minDiff=Long.MAX_VALUE;
        int bestIndex=-1;
        long leftSum=0;
        long rightAvg=0;
        long leftAvg=0;
        for(int i=0;i<nums.length;i++){
            leftSum+=nums[i];
            leftAvg=leftSum/(i+1);
            if(i<nums.length-1){
                rightAvg=(totalsum-leftSum)/(nums.length-i-1);
            }
            else{
                rightAvg=0;
            }
            long diff=Math.abs(leftAvg-rightAvg);
            if(diff<minDiff){
                bestIndex=i;
                minDiff=diff;
            }
        }
        return bestIndex;
    }
}