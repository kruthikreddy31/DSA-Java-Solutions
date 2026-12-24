class Solution {
    public String findLongestWord(String s, List<String> d) {
        int j = 0, k = 0;
        int max = 0;
        String s1 = "";

        List<String> nd = new ArrayList<>();

        for (int i = 0; i < d.size(); i++) {
            j = 0;
            k = 0;

            while (j < d.get(i).length() && k < s.length()) {
                if (s.charAt(k) == d.get(i).charAt(j)) {
                    j++;
                }
                k++;
            }

            if (j == d.get(i).length()) {
                if (j > max) {
                    max = j;
                    nd.clear();
                    nd.add(d.get(i));
                }
                else if (j == max) {
                    nd.add(d.get(i));
                }
            }
        }

        if (nd.isEmpty()) {
            return "";
        }

        Collections.sort(nd);

        return nd.get(0);
    }
}