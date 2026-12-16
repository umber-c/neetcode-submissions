class Solution {
    public boolean isHappy(int n) {
        int i = n;
        HashSet<Integer> visited = new HashSet<>();

        while (i != 1 && !(visited.contains(i))){
            visited.add(i);
            int remaining = i;
            int result = 0;

            while(remaining > 0){
                int digit = remaining % 10;
                result += digit * digit;
                remaining /= 10;
            }
            i = result;
        }
        return i == 1;

        
    }
}
