class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        while(n != 1 && !seen.contains(n)){
            seen.add(n);
            n = Happy(n);
        }
        return n == 1;
    }
    private int Happy(int n){
        int sq = 0;
        while(n>0){
            int digit = n%10;
            sq += digit*digit;
            n /= 10; 
        }
        return sq;
    }
}
