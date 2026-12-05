class Solution {
    public int differenceOfSums(int n, int m) {
        int ans1 = (n * (n + 1)) / 2;

        int k = n / m;
        int div1 = m * (k * (k + 1)) / 2;

        int num1 = ans1 - div1;
        int num2 = div1;

        return num1 - num2;
    }
}