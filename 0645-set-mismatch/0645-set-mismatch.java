class Solution {
    public int[] findErrorNums(int[] nums) {
        int dup = 0;
        int miss = 0;
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i] == nums[i + 1]) {
                dup = nums[i];
            }

            if (nums[i + 1] - nums[i] > 1) {
                miss = nums[i] + 1;
            }
        }

        if (nums[0] != 1) {
            miss = 1;
        }
        else if (nums[nums.length - 1] != nums.length) {
            miss = nums.length;
        }

        return new int[]{dup, miss};
    }
}