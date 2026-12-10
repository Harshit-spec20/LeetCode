import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {
            int oldVal = operations[i][0];
            int newVal = operations[i][1];
            int idx = pos.remove(oldVal);
            nums[idx] = newVal;
            pos.put(newVal, idx);
        }

        return nums;
    }
}