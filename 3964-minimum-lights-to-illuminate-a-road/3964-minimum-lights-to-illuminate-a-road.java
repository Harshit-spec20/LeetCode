class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left] += 1;
                diff[right + 1] -= 1;
            }
        }

        boolean[] visible = new boolean[n];
        int cov = 0;
        for (int i = 0; i < n; i++) {
            cov += diff[i];
            visible[i] = cov > 0;
        }

        int ans = 0;
        int i = 0;
        while (i < n) {
            if (visible[i]) {
                i++;
            } else {
                ans++;
                int pos = Math.min(n - 1, i + 1);
                i = pos + 2;
            }
        }

        return ans;
    }
}