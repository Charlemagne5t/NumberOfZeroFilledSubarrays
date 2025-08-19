class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long res = 0;
        long count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {

                res += (count + 1) * count / 2;

                count = 0;
            } else {
                count++;
            }
        }

        res += (count + 1) * count / 2;

        return res;
    }
}
