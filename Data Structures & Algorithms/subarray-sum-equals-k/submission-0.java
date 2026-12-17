class Solution {
    public int subarraySum(int[] nums, int k) {
        int counter = 0;

        for(int i = 0; i < nums.length; i++){
            int right = i;
            int left = i;
            int currsum = nums[left];
            while (right < nums.length){
                if(currsum == k){
                    counter++;
                }
                right++;
                if (right >= nums.length){
                    break;
                } else {
                    currsum += nums[right];
                }
            }
        }
        return counter;
    }   
}