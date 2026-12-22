class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set=new HashSet<>();
        int left=0;
        int right=0;
        int count=0,curCount=0;
        while(right<s.length())
        {
            while(set.contains(s.charAt(right)))
            {
               set.remove(s.charAt(left));
               left++;
               curCount--;
            }
            set.add(s.charAt(right));
            curCount++;
            right++;
            count=Math.max(count,curCount);
        }
        return count;
    }
}
