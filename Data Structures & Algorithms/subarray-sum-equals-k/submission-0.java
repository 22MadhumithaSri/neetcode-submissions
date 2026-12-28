class Solution {
    public int subarraySum(int[] nums, int k) {
        int count=0;
        int curSum=0;
        Map<Integer,Integer> prefixSum=new HashMap<>();
        prefixSum.put(0,1);
        for(int i=0;i<nums.length;i++)
        {
            curSum+=nums[i];
            if(prefixSum.containsKey(curSum-k))
              count+=prefixSum.get(curSum-k);
            prefixSum.put(curSum,prefixSum.getOrDefault(curSum,0)+1);
        }
        return count;
    }
}