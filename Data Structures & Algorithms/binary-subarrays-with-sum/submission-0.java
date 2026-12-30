class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int count=0;
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
            if(map.containsKey(sum-goal))
            count+=map.get(sum-goal);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
        // int count=0;
        // int left=0,right=0;
        // while(left<=right)
        // {
        //     int sum=0;
        //    sum+=nums[left];
        //    if(sum==goal)
        //      { count++;
        //        right++;
        //      }
        //    else if(sum<goal)
        //      {
        //         right++;
        //      }
        //    else
        //       left++;
        // }
        // return count;
    }
}