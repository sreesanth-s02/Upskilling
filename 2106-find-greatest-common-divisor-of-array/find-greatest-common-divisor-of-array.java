class Solution {
    public int findGCD(int[] nums) {
        int min=nums[0];
        int max=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
            if(nums[i]<min){
                min=nums[i];
            }
        }
        int ans=0;
        for(int i=1;i<=min;i++){
            if(max%i==0 && min%i==0){
                ans=i;
            }
        }
        return ans;
    }
}