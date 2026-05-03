class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int l1= nums1.length;
        int l2= nums2.length;
        int [] arr= new int[l1];
   
        int index=0;
        
        for(int i=0;i<l1;i++){
            int a=nums1[i];
            int res=-1;
            for(int j=0; j<l2;j++){
                if(nums2[j]==a){
                    index=j;
                    break;
                }
                
            }
            for(int m=index+1;m<l2;m++){
                if(nums2[m]>a){
                    res=nums2[m];
                    break;
                }
                
            }
            arr[i]=res;
        }
        return arr;
        
    }
}