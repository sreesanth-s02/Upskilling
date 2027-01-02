class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int value=s.charAt(i)-'0';
                set.add(value);
            }
        }
        if(set.isEmpty()){
            return -1;
        }
        else if(set.size()==1){
            return -1;
        }
        int secondlarge=set.lower(set.last());
        return secondlarge;
    }
}