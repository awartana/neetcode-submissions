class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        int i=0;
        while(i<s.length()){
           if(s.charAt(i)=='}'||s.charAt(i)==']'||s.charAt(i)==')'){
            if(st.isEmpty()){
                return false;
            }
                char ch=st.peek();
                
                    if(((s.charAt(i)=='}')&&(ch!='{'))||((s.charAt(i)==']')&&(ch!='['))||((s.charAt(i)==')')&&(ch!='('))){
                        return false;
                    }
                
                st.pop();
            }
            else{
                st.push(s.charAt(i));
            }
            i++;
        }
            if(st.isEmpty())
{
    return true;
}     
return false;      }





        }
        
    

