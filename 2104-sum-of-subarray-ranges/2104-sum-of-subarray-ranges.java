class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;

        int[] stack = new int[n + 1];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (top >= 0 && nums[stack[top]] <= curr) {
                int mid = stack[top--];
                int left = (top >= 0) ? stack[top] : -1;
                long count = (long) (mid - left) * (i - mid);
                ans += count * nums[mid];
            }
            stack[++top] = i;
        }

        top = -1;
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (top >= 0 && nums[stack[top]] >= curr) {
                int mid = stack[top--];
                int left = (top >= 0) ? stack[top] : -1;
                long count = (long) (mid - left) * (i - mid);
                ans -= count * nums[mid];
            }
            stack[++top] = i;
        }

        return ans;
    }
}