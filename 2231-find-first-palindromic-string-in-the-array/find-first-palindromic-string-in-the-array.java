class Solution {
    public String firstPalindrome(String[] words) {
        String s = "";

        for (int i = 0; i < words.length; i++) {
            int j = 0;
            int k = words[i].length() - 1;

            while (j < k) {
                if (words[i].charAt(j) != words[i].charAt(k)) {
                    break;
                }

                j++;
                k--;
            }

            if (j >= k) {
                return words[i];
            }
        }

        return s;
    }
}