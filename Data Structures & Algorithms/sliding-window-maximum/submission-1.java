class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int[] ans=new int[n-k+1];
       /** int l=0;
        int r=k-1;
        int n=nums.length;
        int[] ans=new int[n-k+1];
        int[] arr=new int[k];
        for(int i=0;i<=r;i++){
            arr[i]=nums[i];
        }
        Arrays.sort(arr);
        int max=arr[k-1];
        l++;
        r++;
        ans[0]=arr[k-1];
        while(r<n){
            if(nums[r]>max){
                max=nums[r];
                ans[l]=max;
                arr[0]=max;
                Arrays.sort(arr);
            }
            else{
                arr[0]=nums[r];
                Arrays.sort(arr);
                ans[l]=arr[k-1];
            }
            l++;
            r++;
            }
            return ans;**/
            Deque<Integer> dq=new ArrayDeque<>();
            for(int i=0;i<n;i++){
                //Remove indices that are out of current sliding window
                while(!dq.isEmpty()&&dq.peekFirst()<i-k+1){
                    dq.pollFirst();
                }
                //Remove smaller elements back as they won't be needed
                while(!dq.isEmpty()&&nums[dq.peekLast()]<nums[i]){
                    dq.pollLast();

                }
                //Add current element index
                dq.offerLast(i);
                if(i>=k-1){ //bcs if i<k-1 that means the window has not reached its max length
                    ans[i-k+1]=nums[dq.peekFirst()];
                    //i-k+1 is the index of eloement in answer
                }
                
            }
            return ans;
        }
        
    }

