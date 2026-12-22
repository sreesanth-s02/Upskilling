class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (char c : s.toCharArray()) {
            int idx = c - 'a';
            if (freq[idx] == 0) {
                distinct++;
            }
            freq[idx]++;
        }

        if (distinct <= k) {
            return 0;
        }

        java.util.Arrays.sort(freq);
        int toRemove = distinct - k;
        int deletions = 0;

        for (int count : freq) {
            if (count == 0) {
                continue;
            }
            deletions += count;
            toRemove--;
            if (toRemove == 0) {
                break;
            }
        }

        return deletions;
    }
}