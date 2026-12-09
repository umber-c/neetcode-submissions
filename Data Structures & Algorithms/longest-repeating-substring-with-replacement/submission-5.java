
class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> characterCount = new HashMap<>();

        int i = 0;
        int j = 0;
        int best = 0;

        while (j < s.length()) {
            char item = s.charAt(j);
            int count = characterCount.getOrDefault(item, 0) + 1;
            characterCount.put(item, count);

            int maxFreq = Collections.max(characterCount.values());

            while ((j - i + 1) - maxFreq > k) {
                char leaving = s.charAt(i);
                characterCount.put(leaving, characterCount.get(leaving) - 1);
                i++;

                maxFreq = Collections.max(characterCount.values());
            }

            best = Math.max(best, j - i + 1);
            j++;
        }

        return best;
    }
}