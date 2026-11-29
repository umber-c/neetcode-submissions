class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> character = new HashSet<>();
        int answer = 0;
        int l = 0;

        for (int r = 0; r < s.length(); r++){
            char letterR = s.charAt(r);
            
            while (character.contains(letterR) == true){
                character.remove(s.charAt(l));
                l++;
            }
            character.add(letterR);
            
            answer = Math.max(r-l+1,answer);
        }
        return answer;
    }
}
