class Solution {
    public String minWindow(String s, String t) {
        int n1=t.length();
        int n2=s.length();
        int length=Integer.MAX_VALUE;
        int start=0;
        
        
        int count=n1; //Total no. of characters we need to find...
        HashMap<Character,Integer> m=new HashMap<>();
        if(n1>n2){
            return "";
        }   
          for(int i=0;i<n1;i++){
            m.put(t.charAt(i),m.getOrDefault(t.charAt(i),0)+1);
          }   
          int l=0;
          int r=0;
          while(r<n2){
            char ch=s.charAt(r);
            
            if(m.containsKey(ch)){
                if(m.get(ch)>0){
                count--;
                }
                
                m.put(ch,m.get(ch)-1);
            }
            
            while(count==0){
                 if(r-l+1<length){
                    length=r-l+1;
                    start=l;
                 }
                 char left=s.charAt(l);
                 if(m.containsKey(left)){
                    m.put(left,m.get(left)+1);
                    if(m.get(left)>0){
                    count++;
                    }
                 } l++;
            }
            
            r++;
          }
    if(length == Integer.MAX_VALUE) return "";

        return s.substring(start,start+length);
    }}
