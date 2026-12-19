class Solution {
    public int differenceOfSums(int n, int m) {
        int total = n*(n+1)/2;
        int terms = n / m;
        int divisible = m * (terms * (terms+1) / 2);
        int notDivisible = total - divisible;
        return notDivisible - divisible;
    }
}