class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> m=new HashMap<>();
        int l=0;
        int r=0;
        int length=0;
        int n=s.length();
        int maxfreq=0;
        while(r<n){
            m.put(s.charAt(r),m.getOrDefault(s.charAt(r),0)+1);
            maxfreq=Math.max(maxfreq,m.get(s.charAt(r)));
             while((r-l+1)-maxfreq>k){
                char left=s.charAt(l);
                m.put(left,m.get(left)-1);
                l++;
                
            }
            length=Math.max(length,r-l+1);
            r++;
        }
        return length;
        
    }
}
