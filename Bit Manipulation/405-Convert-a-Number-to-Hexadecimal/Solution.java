class Solution {
    public String toHex(int num) {

        if (num == 0) {
            return "0";
        }

        String hex = "0123456789abcdef";

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < 8 && num != 0; i++) {

            int digit = num & 15;

            ans.append(hex.charAt(digit));

            num = num >>> 4;
        }

        return ans.reverse().toString();
    }
}
