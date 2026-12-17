class Solution {
    public int[] singleNumber(int[] nums) {

        int xor = 0;

        // Step 1: XOR all elements
        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ nums[i];
        }

        // Step 2: Find the rightmost set bit
        int bit = xor & (-xor);

        int a = 0;
        int b = 0;

        // Step 3: Divide numbers into two groups
        for (int i = 0; i < nums.length; i++) {

            if ((nums[i] & bit) == 0) {
                a = a ^ nums[i];
            } else {
                b = b ^ nums[i];
            }
        }

        return new int[]{a, b};
    }
}
