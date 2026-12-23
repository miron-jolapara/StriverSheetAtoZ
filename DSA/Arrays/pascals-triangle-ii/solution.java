class Solution {
    public int[] pascalTriangleII(int r) {
        int[] result = new int[r];
        long val = 1;

        for (int i = 0; i < r; i++) {
            result[i] = (int) val;
            val = val * (r - 1 - i) / (i + 1);
        }

        return result;
    }
}