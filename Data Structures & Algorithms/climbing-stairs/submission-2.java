class Solution {
    int[] cache;
    public int climbStairs(int n) {
        cache = new int[n+1];
        Arrays.fill(cache,-1);
        return f(n);
    }
    public int f(int n){
        if (n <= 2){
            return n;
        }
        if(cache[n] != -1){
            return cache[n];
        }
        cache[n] = f(n-1) + f(n-2);
         
        return cache[n];
    }
}
