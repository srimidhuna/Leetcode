class Solution {
    public long maxProduct(int[] nums) {

        int max = 0;
        int s =  0;

        for (int i = 0; i < nums.length; i++) {

            if (Math.abs(nums[i]) > max) {
                s = max;
                max = Math.abs(nums[i]);
            }
            else if (Math.abs(nums[i]) > s) {
                s = Math.abs(nums[i]);
            }
        }

        return (long) max * s * 100000;
    }
}