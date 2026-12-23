class Solution {
    public boolean backspaceCompare(String s, String t) {
        char ch1[]=s.toCharArray();
        char ch2[]=t.toCharArray();
        int n1=s.length();
        int n2=t.length();
        int i=0,j=0,k=0;
        while(i<n1){
            if(ch1[i]=='#'){
                if(k>0){
                k--;
                }
            }
            else{
             ch1[k]=ch1[i];   
            k++;
        }
        i++;
        }
        s=new String(ch1,0,k);
        k=0;
         while(j<n2){
            if(ch2[j]=='#'){
               if(k>0){
                k--;
                }
            }
            else{
             ch2[k]=ch2[j];   
            k++;
        }
    j++;
         }
        t=new String(ch2,0,k);
       return s.equals(t);
        }
}