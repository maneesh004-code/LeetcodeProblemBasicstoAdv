class Solution {
    public int countPrimeSetBits(int left, int right) {

        int ans = 0;

        for (int i = left; i <= right; i++) {

            int num = i;
            int count = 0;

            // Count set bits
            while (num > 0) {
                if ((num & 1) == 1) {
                    count++;
                }

                num = num >> 1;
            }

            // Check whether count is prime
            boolean prime = true;

            if (count <= 1) {
                prime = false;
            } else {
                for (int j = 2; j < count; j++) {
                    if (count % j == 0) {
                        prime = false;
                        break;
                    }
                }
            }

            if (prime == true) {
                ans++;
            }
        }

        return ans;
    }
}
