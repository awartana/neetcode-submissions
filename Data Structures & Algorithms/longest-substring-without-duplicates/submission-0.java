class Solution {
    public int lengthOfLongestSubstring(String s) {
    
    HashMap<Character,Integer> m=new HashMap<>();
        int l=0;
        int r=0;
        int n=s.length();
        int length=0;

        while(r<n){
            m.put(s.charAt(r),m.getOrDefault(s.charAt(r),0)+1);
            
            while(m.get(s.charAt(r))>1){
                
                m.put(s.charAt(l),m.get(s.charAt(l))-1);
                l++;
            }
                
                
            
            
            length=Math.max(r-l+1,length);
            r++;
        }
        return length;
        
    }
}
