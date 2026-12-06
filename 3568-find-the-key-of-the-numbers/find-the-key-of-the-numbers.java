class Solution {
    public int generateKey(int num1, int num2, int num3) {
        StringBuilder sb1= new StringBuilder();
        StringBuilder sb2= new StringBuilder();
        StringBuilder sb3= new StringBuilder();
        for(int i=1;i<=4-String.valueOf(num1).length();i++){
            sb1.append("0");
        }
        sb1.append(num1);
        for(int i=1;i<=4-String.valueOf(num2).length();i++){
            sb2.append("0");
        }
        sb2.append(num2);
        for(int i=1;i<=4-String.valueOf(num3).length();i++){
            sb3.append("0");
        }
        sb3.append(num3);
        StringBuilder res=new StringBuilder();
        for(int i=0;i<4;i++){
            int key=Math.min(Character.getNumericValue(sb1.charAt(i)),Math.min(Character.getNumericValue(sb2.charAt(i)),Character.getNumericValue(sb3.charAt(i))));
            res.append(key);
        }
        int ans=Integer.parseInt(res.toString());
        return ans;
    }
}