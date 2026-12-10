class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character,Character> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            char b=t.charAt(i);
            if(map.get(a)==null){
                if(map.containsValue(b)) return false;
                map.put(a,b);
            }
            else{
                char value=map.get(a);

                if(value!=b){
                    return false;
                }
            }
        }
        return true;
    }
}