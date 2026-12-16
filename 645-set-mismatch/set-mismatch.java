class Solution {
    public int[] findErrorNums(int[] nums) {
        
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int[] ans=new int[2];
        for(int i=1;i<=nums.length;i++){
            if(!map.containsKey(i)){
                ans[1]=i;
            }
            else{
                int value=map.get(i);
                if(value>1){
                    ans[0]=i;
                    
                }
            }
        }
        return ans;
    }
}