class Solution {
    public String replaceDigits(String s) {
        char[] chars= s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            int offset=s.charAt(i)-'0';
            chars[i]=(char)(chars[i-1]+offset);
        }
        return new String(chars);
    }
}