class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                count++;
            }
        }
        if (count <= k) {
            return 0;
        }
        Arrays.sort(freq);

        int del = 0;
        int need = count - k;

        for (int i = 0; i < 26 && need > 0; i++) {
            if (freq[i] > 0) {
                del += freq[i];
                need--;
            }
        }

        return del;
    }
}