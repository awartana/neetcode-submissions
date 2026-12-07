class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> st=new Stack<>();
        int i=0;
        while(i<tokens.length){
            if((tokens[i].equals("+"))||(tokens[i].equals("*"))||(tokens[i].equals("-"))||(tokens[i].equals("/"))){
                 int a=Integer.parseInt(st.pop());
                 int b=Integer.parseInt(st.pop());
                 int c;
                 if(tokens[i].equals("+")){
                    c= b+a;

                 }
                 else if(tokens[i].equals("-")){
                    c= b-a;

                 }
                 else if(tokens[i].equals("*")){
                     c=b*a;
                 }
                 else{
                     c=b/a;
                 }
                 st.push(String.valueOf(c));
            }
            else{
                st.push(tokens[i]);
            }
            i++;
        }

return Integer.parseInt(st.pop());
        
    }
}
