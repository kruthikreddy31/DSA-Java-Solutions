class Solution {
    public boolean wordPattern(String p, String s) {

        HashMap<Character,String> map = new HashMap<>();
        String a[] = s.split(" ");

        if(p.length() != a.length) {
            return false;
        }

        int i = 0, j = 0;

        while(i < p.length() && j < a.length) {

            if(!map.containsKey(p.charAt(i))) {

                if(map.containsValue(a[j])) {
                    return false;
                }

                map.put(p.charAt(i), a[j]);
            }
            else {
                if(!map.get(p.charAt(i)).equals(a[j])) {
                    return false;
                }
            }

            j++;
            i++;
        }

        return true;
    }
}