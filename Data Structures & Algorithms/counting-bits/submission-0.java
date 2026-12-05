class Solution {
    public int[] countBits(int n) {
        int []res = new int[n+1];
        int k = 0;
        for(int i=0;i<=n;i++){
            res[k] = Integer.bitCount(i);
            k++;
        }
        return res;

    }
}
