class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        HashMap<Character,Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();

        if(s.length() < p.length()) {
            return list;
        }

        for(int i = 0; i < p.length(); i++) {
            map.put(p.charAt(i),map.getOrDefault(p.charAt(i), 0) + 1);
        }

        int left = 0, right = 0;
        int count = 0;

        while(right < s.length()) {

            char ch = s.charAt(right);

            if(map.containsKey(ch)) {
                if(map.get(ch) > 0) {
                    count++;
                }

                map.put(ch, map.get(ch) - 1);
            }

            right++;

            if(count == p.length()) {
                list.add(left);
            }

            if(right - left == p.length()) {

                char out = s.charAt(left);

                if(map.containsKey(out)) {
                    if(map.get(out) >= 0) {
                        count--;
                    }

                    map.put(out, map.get(out) + 1);
                }

                left++;
            }
        }

        return list;
    }
}