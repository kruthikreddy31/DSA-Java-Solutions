class Solution {
    public int compress(char[] ch) {
        int n = ch.length;
        int i = 0, j = 0;
        int a = 0, c = 0;
        while(i < n) {
            j = i;
            while(j < n && ch[i] == ch[j]) {
                j++;
            }
            a = j - i;
            if(a == 1) {
                ch[c++] = ch[i];
            }
            else {
                ch[c++] = ch[i];
                String temp = String.valueOf(a);
                for(int k = 0; k < temp.length(); k++) {
                    ch[c++] = temp.charAt(k);
                }
            }
            i = j;
        }
        return c;
    }
}