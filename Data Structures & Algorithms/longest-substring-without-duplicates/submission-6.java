class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        HashSet<Character> letters = new HashSet<>();
        int counter = 0;
        int answer = 0;
        int l = 0;

        for (int r = 0; r < s.length(); r++){
            while (letters.contains(s.charAt(r))) {
                letters.remove(s.charAt(l));
                l++;
                counter--;
            } 
            letters.add(s.charAt(r));
            counter++;
            
            answer = Math.max(answer, counter);
        }
        return answer;
    }
}
