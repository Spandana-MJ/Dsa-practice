/* Given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

You must solve this problem without using the library's sort function.

 

Example 1:

Input: nums = [2,0,2,1,1,0]
Output: [0,0,1,1,2,2] */

/* Time complexity:0(N)
Space Complexity:0(1) 

Brute force solution*/

class Solution {
    public void sortColors(int[] nums) {
      int zero=0;
      int one=0;
      int two=0;
      for(int i=0;i<nums.length;i++)
      {
        if(nums[i]==0)
        {
            zero++;

        }
        else if(nums[i]==1)
        {
            one++;
        }
        else{
            two++;
        }
      }
      int index=0;
      while(zero>0)
      {
        nums[index]=0;
        index++;
        zero--;
      }
       while(one>0)
      {
        nums[index]=1;
        index++;
        one--;
      }
       while(two>0)
      {
        nums[index]=2;
        index++;
        two--;
      }
    }

}

/* Time complexity:0(N)
Space Complexity:0(1) 

optimal solution*/

class Solution {
    public void sortColors(int[] nums) {
      int low=0;
        int mid=0;
        int high=nums.length-1;
        while(mid<=high)
        {
            if(nums[mid]==0)
            {
                int temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;
                low++;
                mid++;
            }
            else if(nums[mid]==1)
            {
                mid++;
            }
            else{
                int temp=nums[mid];
                nums[mid]=nums[high];
                nums[high]=temp;
                high--;
            }
        }
    }
}