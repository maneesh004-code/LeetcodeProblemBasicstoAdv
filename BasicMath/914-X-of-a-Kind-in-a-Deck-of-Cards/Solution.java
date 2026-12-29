class Solution {
    public boolean hasGroupsSizeX(int[] deck) {

        int[] freq = new int[10000];

        // Step 1: Count frequency of each number
        for (int i = 0; i < deck.length; i++) {
            freq[deck[i]]++;
        }

        // Step 2: Find GCD of all frequencies
        int gcd = 0;

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {

                if (gcd == 0) {
                    gcd = freq[i];
                } else {
                    int a = gcd;
                    int b = freq[i];

                    // Find GCD using Euclidean algorithm
                    while (b != 0) {
                        int rem = a % b;
                        a = b;
                        b = rem;
                    }

                    gcd = a;
                }
            }
        }

        // Step 3: Group size must be greater than 1
        return gcd >= 2;
    }
}
