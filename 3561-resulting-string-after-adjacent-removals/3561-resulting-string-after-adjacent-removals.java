class Solution {
    public String resultingString(String s) {
        char[] ans = new char[s.length()];
        int n = 0;
        for (char c : s.toCharArray()) {
            if (n > 0 && (Math.abs(ans[n - 1] - c) == 1
                    || Math.abs(ans[n - 1] - c) == 25)) {
                n--;
            } else {
                ans[n++] = c;
            }
        }
        return new String(ans, 0, n);
    }
}