class Solution {
    public List<String> findRepeatedDnaSequences(String s) {

        HashMap<String,Integer> map=new HashMap<>();
        ArrayList<String> list=new ArrayList<>();

        int i=0,j=9;
        if(s.length()<10){
            return list;
        }

        while(j<s.length()){
            map.put(s.substring(i,j+1),map.getOrDefault(s.substring(i,j+1),0)+1);
            if(map.get(s.substring(i,j+1)) == 2) {
                list.add(s.substring(i,j+1));
            }
            i++;
            j++;
        }
        return list;
    }
}