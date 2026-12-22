class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int cnt = 0;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                cnt++;
            }
        }

        if (cnt <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int dst = cnt - k;
        int dlt = 0;

        for (int i = 0; i < freq.length; i++) {
            if (dst == 0) {
                break;
            }
            if (freq[i] > 0) {
                dlt += freq[i];
                dst--;
            }
        }

        return dlt;
    }
}
