class Solution {
    public int search(int[] nums, int target) {
        // int n = nums.length;
        // int low = 0;
        // int high = n -1;
        // while(low <=high)
        // {
        //     int mid = (low + high)/2;
        //     if(target == nums[mid]) return mid;
        //     else if(target < nums[mid]) high = mid-1;
        //     else low = mid+1;
        // }
        // return -1;
        int n = nums.length;
        int x = recursive_search(nums,0,n-1,target);
        return x;

    }
    public int recursive_search(int[] nums, int low, int high, int target)
{
    if(low > high) return -1;
    int mid = low +(high-low)/2;
    if(target == nums[mid]) return mid;
    else if(target < nums[mid])
    {
        return recursive_search(nums,low,mid-1, target);
    }
    else{
        return recursive_search(nums,mid+1,high, target);
    }
}


    
}

