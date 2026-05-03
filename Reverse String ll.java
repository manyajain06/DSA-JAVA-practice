class Solution {
    public void reverse (char[]ch,int start,int end){
        while(start<end){
            char temp = ch[start];
            ch[start]=ch[end];
            ch[end]=temp;
            start++;
            end--;
        }
    }
    public String reverseStr(String s, int k) {
        char[]ch=s.toCharArray();
        int i=0;
        int n=ch.length-1;
        while(i<n){
            int j=Math.min(i+k-1,n);
            reverse(ch,i,j);
            i=i+2*k;
        }
        return new String(ch);
        
    }
}