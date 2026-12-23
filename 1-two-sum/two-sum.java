import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int ans[] = new int[2];
        for(int num=0;num<=nums.length-1;num++){
            int diff = target - nums[num];
            if(map.containsKey(diff)){
                ans[0]=map.get(diff);
                ans[1]=num;
                return ans;
            }
            else{
                map.put(nums[num],num);
            }
        }
        return new int[]{-1,-1};
  }
}