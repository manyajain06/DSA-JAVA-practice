class Solution {
    public int calPoints(String[] operations) {
       Stack<Integer>stack=new Stack<>();
       int l1=0;
      int l2=0;
       int sew=0;
       int peek=0;
       int new_score=0;
       int res=0;
       int a=0;
       
       for(String c:operations){
        if (!c.equals("C") && !c.equals("D") && !c.equals("+")) {
                stack.push(Integer.parseInt(c));
            }
        
        if(c.equals("+")){
             l1=stack.pop();
             l2=stack.pop();
            
             sew= l1+l2;
            

            stack.push(l2);
            stack.push(l1);
            stack.push(sew);
        }
        if(c.equals("D")){
             peek=stack.peek();
            
             new_score= peek*2;
           
            stack.push(new_score);
        }
        if(c.equals("C")){
            stack.pop();
        }

        
           
    
       }
   for(int e:stack){
    
    res+=e;
   }
   return res;
    
}
}