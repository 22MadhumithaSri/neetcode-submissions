// class Solution {
//     public int[] productExceptSelf(int[] nums) {
//         int[] prefix=new int[nums.length];
//         int pPrefix=1;
//         for(int i=0;i<nums.length;i++)
//         {
//           prefix[i]=pPrefix;
//           pPrefix=pPrefix*nums[i-1];
//         }
//         1,1,2,8
//         48,24,6,1
//     }
// }  

public class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        res[0] = 1;
        for (int i = 1; i < n; i++) {
            res[i] = res[i - 1] * nums[i - 1];
        }

        int postfix = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] *= postfix;
            postfix *= nums[i];
        }
        return res;
    }
}
