class Solution {
    public int[] frequencySort(int[] nums) {
        
        HashMap<Integer, Integer> count = new HashMap<>();
        int[] answer = new int [nums.length];

        for (int num : nums){
            int oldcount = count.getOrDefault(num, 0);
            int newCount = oldcount + 1;
            count.put(num, newCount);
        }
        //3 -> 1
        //1 -> 2
        //2 -> 3 
        int i = 0;

while (!count.isEmpty()) {
    int lowestFreq = Collections.min(count.values());
    int chosen = Integer.MIN_VALUE;

    for (int number : count.keySet()) {
        if (count.get(number) == lowestFreq) {
            chosen = Math.max(chosen, number);
        }
    }

    for (int copies = 0; copies < lowestFreq; copies++) {
        answer[i] = chosen;
        i++;
    }

    count.remove(chosen);
}
        return answer;
    }
}