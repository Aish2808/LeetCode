class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int sum = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < nums.length - 2; i++) {
            int l = i + 1;
            int r = nums.length - 1;
            while (l < r) {
                int cs = nums[i] + nums[l] + nums[r];
                if (Math.abs(sum - target) > Math.abs(cs - target)) {
                    sum = cs;
                }
                if (cs > target) {
                    r--;
                } else if (cs < target) {
                    l++;
                } else {
                    return cs;
                }
            }
        }
        return sum;
    }
}