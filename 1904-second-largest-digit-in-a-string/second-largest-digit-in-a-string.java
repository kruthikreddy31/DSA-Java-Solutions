class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int slargest = -1;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int num = c - '0'; 

                if (num > largest) {
                    slargest = largest;
                    largest = num;
                } else if (num < largest && num > slargest) {
                    slargest = num;
                }
            }
        }
        return slargest;
    }
}