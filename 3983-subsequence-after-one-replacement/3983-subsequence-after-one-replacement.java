class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] prefixEnd = new int[n];
        int ti = 0;
        for (int i = 0; i < n; i++) {
            prefixEnd[i] = (i == 0) ? -1 : ti - 1;
            if (ti >= m) {
                prefixEnd[i] = m;
                continue;
            }
            while (ti < m && t.charAt(ti) != s.charAt(i)) {
                ti++;
            }
            if (ti == m) {
                for (int k = i + 1; k < n; k++) {
                    prefixEnd[k] = m;
                }
                break;
            }
            ti++;
        }

        if (prefixEnd[n - 1] < m && ti <= m && matchesAll(s, t)) {
            return true;
        }

        int[] suffixStart = new int[n];
        int tj = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            suffixStart[i] = (i == n - 1) ? m : tj + 1;
            if (tj < 0) {
                suffixStart[i] = -1;
                continue;
            }
            while (tj >= 0 && t.charAt(tj) != s.charAt(i)) {
                tj--;
            }
            if (tj < 0) {
                for (int k = i - 1; k >= 0; k--) {
                    suffixStart[k] = -1;
                }
                break;
            }
            tj--;
        }

        for (int i = 0; i < n; i++) {
            int left = prefixEnd[i];
            int right = suffixStart[i];
            if (left != m && right != -1 && right - left >= 2) {
                return true;
            }
        }

        return false;
    }

    private boolean matchesAll(String s, String t) {
        int i = 0;
        int j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}