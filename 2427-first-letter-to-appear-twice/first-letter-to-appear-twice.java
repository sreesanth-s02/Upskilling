class Solution {
    public char repeatedCharacter(String s) {
        boolean[] seen = new boolean[26]; // Lowercase English letters 'a'-'z'
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int idx = c - 'a';
            if (seen[idx]) {
                return c;
            }
            seen[idx] = true;
        }
        return ' ';
    }
}