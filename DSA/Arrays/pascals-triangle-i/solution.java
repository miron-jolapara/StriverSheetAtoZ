class Solution {
    public int pascalTriangleI(int r, int c) {
        int n = r - 1;
        int k = c - 1;

        long ans = 1;

        for (int i = 0; i < k; i++) {
            ans = ans * (n - i) / (i + 1);
        }

        return (int) ans;
    }
}