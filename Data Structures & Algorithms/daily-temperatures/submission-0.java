class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st=new Stack<>();
        int i=0;
        int[] result=new int[temperatures.length];
        while(i<temperatures.length){
            if(st.isEmpty()){
                st.push(i);
            }
            if(temperatures[i]<temperatures[st.peek()]){
                st.push(i);

            }
            else{
                
                while(!st.isEmpty()&&temperatures[st.peek()]<temperatures[i]){
                    
                    int idx=st.pop();
                    result[idx]=i-idx;
                    
                    
                    



                }
                st.push(i);
                i++;
            }

        }
        return result;
         
        
    }
}
