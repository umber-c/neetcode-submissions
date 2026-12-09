class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> characterCount = new HashMap<>();

        int i = 0;
        int j = 0;
        int maxFreq = 0;
        int best = 0;

        while (j < s.length()) {
            char item = s.charAt(j);
            int count = characterCount.getOrDefault(item, 0) + 1;
            characterCount.put(item, count);
            maxFreq = Math.max(maxFreq, count);

            int change = (j - i + 1) - maxFreq;

            if (change > k) {
                char leaving = s.charAt(i);
                characterCount.put(leaving, characterCount.get(leaving) - 1);
                i++;
            }

            best = Math.max(best, j - i + 1);
            j++;
        }

        return best;
    }
}