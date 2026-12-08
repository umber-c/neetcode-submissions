class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length-1;

        if (nums[r] > nums[l]){
            return nums[0];
        }

        while (l < r){

            int mid = l + (r - l)/2; //avoid overflow

            if (nums[mid] < nums[r]){
                r = mid;
            } else if (nums[mid] > nums[r]){
                l = mid + 1;
            } else {
                break;
            }

        }
        return nums[r];
    }   

}
