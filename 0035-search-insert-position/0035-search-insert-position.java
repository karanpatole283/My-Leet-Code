class Solution {
    public int searchInsert(int[] nums, int target) {
        int n = nums.length;
        int x = recursive(nums,0,n-1,target);
        return x;
    }

    public int recursive(int[] nums, int low, int high, int target)
    {
        if(low>high) return low;
        int mid = low + (high-low)/2;

        if(target ==nums[mid])
        {
            return mid;
        }
        else if(target < nums[mid])
        {
            return recursive(nums, low, mid-1, target);
        }
        else
        {
            return recursive(nums, mid+1, high, target);
        }

    }
}