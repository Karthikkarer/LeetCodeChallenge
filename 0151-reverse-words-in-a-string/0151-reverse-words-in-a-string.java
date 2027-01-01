class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        String result = "";
        s = new StringBuilder(s).reverse().toString();

        for (int i = 0; i < n; i++) {
            StringBuilder rev = new StringBuilder();
            while (i < n && s.charAt(i) != ' ') {
                rev.append(s.charAt(i));
                i++;
            }
            rev.reverse();
            if (rev.length() > 0) {
                result += " " + rev.toString();
            }
        }
        return result.substring(1);
    }
}