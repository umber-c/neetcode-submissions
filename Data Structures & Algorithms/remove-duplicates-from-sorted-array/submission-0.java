class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0){return 0;}
        int i = 0;
        int j = 1;
        int counter = 1;

        while (j < nums.length){
            if (nums[i] != nums[j]){
                counter++;
                i++;
                nums[i] = nums[j];
            }
            j++;
        }
        return counter;
        
    }
}