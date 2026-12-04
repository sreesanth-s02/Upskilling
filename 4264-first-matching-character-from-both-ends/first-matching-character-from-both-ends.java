class Solution {
    public int firstMatchingIndex(String s) {
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==s.charAt(s.length()-i-1)){
                ans=Math.min(ans,i);
            }
        }
        if(ans==Integer.MAX_VALUE){
            return -1;
        }
        return ans;
    }
}