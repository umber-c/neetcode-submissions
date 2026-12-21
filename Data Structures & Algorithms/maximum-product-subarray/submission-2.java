class Solution {
    public int maxProduct(int[] nums) {
        
        int n = nums.length;
        int max = nums[0];
        int min = nums[0];
        int result = nums[0];

        for (int i = 1; i < n; i++){
            int current = nums[i];

            int optionA = current;
            int optionB = current * max;
            int optionC = current * min;

            max = Math.max(optionA, Math.max(optionB, optionC));
            min = Math.min(optionA, Math.min(optionB, optionC));

            result = Math.max(result,max);
        }

        return result;
    }   
}
