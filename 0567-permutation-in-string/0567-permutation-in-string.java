class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k = s1.length();
        if (k > s2.length())
            return false;
        int[] window = new int[26];
        int[] target = new int[26];
        for (int i = 0; i < k; i++) {
            target[s1.charAt(i) - 'a']++;
            window[s2.charAt(i) - 'a']++;
        }
        for (int i = k; i < s2.length(); i++) {
            if (java.util.Arrays.equals(target, window))
                return true;
            window[s2.charAt(i - k) - 'a']--;
            window[s2.charAt(i) - 'a']++;
        }
        return java.util.Arrays.equals(target, window);
    }
}