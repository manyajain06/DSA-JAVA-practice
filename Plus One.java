class Solution {
    public int[] plusOne(int[] digits) {
        int l=digits.length;
        for (int i = digits.length - 1; i >= 0; i--){
        if(digits[i]<9){
            
            digits[i]=digits[i]+1;
        
         return digits;
        
    }
    digits[i]=0;
        }
    int [] new_dig= new int[l+1];
    new_dig[0]=1;
    return new_dig;

}
}