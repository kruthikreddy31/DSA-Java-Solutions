class Solution {
    public String mergeAlternately(String w1, String w2) {
        int i=0,j=0,k=0;
        char ch[]=new char[w1.length()+w2.length()];
        while(i<w1.length() && j<w2.length()){
            ch[k++]=w1.charAt(i++);
            ch[k++]=w2.charAt(j++);
        }
        while(i<w1.length()){
            ch[k++]=w1.charAt(i++);
        }
        while(j<w2.length()){
            ch[k++]=w2.charAt(j++);
        }
    return new String(ch);
    }

}