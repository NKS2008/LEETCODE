class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if (m < n) return false;
        int a = 0;
        int b = 0;
        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);
            int B = (b < n && s.charAt(b) == ch) ? b + 1 : b;
            b = Math.max(a + 1,B);
            if (a < n && s.charAt(a) == ch) {
                a++;
            }
        }
        return b >= n;
    }
}