class Solution {
    public List<String> findAndReplacePattern(String[] w, String p) {

        HashMap<Character,Character> map1 = new HashMap<>();
        HashMap<Character,Character> map2 = new HashMap<>();

        ArrayList<String> list = new ArrayList<>();

        char ts1[] = p.toCharArray();

        int i=0,j=0,count=0;

        for(i=0; i<w.length; i++) {

            char ts2[] = w[i].toCharArray();

            map1.clear();
            map2.clear();

            j=0;
            count=0;

            if(ts1.length != ts2.length) {
                continue;
            }

            while(j<ts2.length) {

                if(map1.containsKey(ts1[j])) {
                    if(map1.get(ts1[j]) != ts2[j]) {
                        break;
                    }
                }

                if(map2.containsKey(ts2[j])) {
                    if(map2.get(ts2[j]) != ts1[j]) {
                        break;
                    }
                }

                map1.put(ts1[j],ts2[j]);
                map2.put(ts2[j],ts1[j]);

                count++;
                j++;
            }

            if(count==ts2.length) {
                list.add(w[i]);
            }
        }

        return list;
    }
}