class Solution {
    public int subarraySum(int[] nums, int k) {
        int counter = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        int[] summation = new int[nums.length];
        summation[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            summation[i] = summation[i - 1] + nums[i];
        }

        for (int j = 0; j < nums.length; j++) {
            int currentSum = summation[j];

            if (currentSum == k) {
                counter++;
            }
            int target = currentSum - k;

            int matches = map.getOrDefault(target, 0);
            counter += matches;

            int oldCount = map.getOrDefault(currentSum, 0);
            map.put(currentSum, oldCount + 1);
            
        }
        return counter;
    }
}