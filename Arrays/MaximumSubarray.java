/* Given an integer array nums, find the subarray with the largest sum, and return its sum.

 

Example 1:

Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum 6.*/

/* Time:0(n^2)
space:0(1)
Brute force solution */

class Solution {
    public int maxSubArray(int[] nums) {
   int maxSum=nums[0];
  
   for(int i=0;i<nums.length;i++)
   {
    int currentSum=0;
    for(int j=i;j<nums.length;j++)
    {
        currentSum+=nums[j];
        maxSum=Math.max(currentSum,maxSum);
    }
   }
   return maxSum;
    }
}



/* Time:0(n)
space:0(1)
optimal solution  */

class Solution {
    public int maxSubArray(int[] nums) {
    int currentSum=nums[0];
    int maxSum=nums[0];
    for(int i=1;i<nums.length;i++)
    {
        currentSum=Math.max(nums[i],nums[i]+currentSum);
        maxSum=Math.max(maxSum,currentSum);
    }
    return maxSum;
    }
}
