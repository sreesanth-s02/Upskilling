class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        ArrayList<String> list = new ArrayList<>();
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<list1.length;i++){
            map.put(list1[i],i);
        }
        int minsum=Integer.MAX_VALUE;
        for(int i=0;i<list2.length;i++){
            if(map.get(list2[i])!=null){
                int index=map.get(list2[i]);
                int leastsum=index+i;
                if(leastsum<minsum){
                    list.clear();
                    list.add(list2[i]);
                    minsum=leastsum;
                }
                else if(leastsum==minsum){
                    list.add(list2[i]);
                }
            }
        }
        String[] ans=new String[list.size()];
        for(int i=0;i<list.size();i++){
            ans[i]=list.get(i);
        }
        return ans;
    }
}