class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        int l=0;
        int r=0;
        int curr=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            int fix=nums[i];
            
            l=i+1;
            r=nums.length-1;
            while(l<r)
            {
                 curr=nums[l]+nums[r]+fix;
                if(curr==0)
                {
                    List<Integer> result =new ArrayList<>();
                    result.add(fix);
                    result.add(nums[l]);
                    result.add(nums[r]);
                    if(!res.contains(result))
                    {
                    res.add(result);
                    }
                    l++;
                    r--;

                    
                }
                if(curr<0)
                {
                    l++;
                }
                else if(curr>0)
                {
                   r--;
                }
            }
            
            



        }
   return res;
    }
}
