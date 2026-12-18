class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }

        boolean[] notPrime = new boolean[n];
        int count = 0;

        for (int num = 2; num < n; num++) {
            if (!notPrime[num]) {
                count++;

                if ((long) num * num < n) {
                    for (int cut = num * num; cut < n; cut += num) {
                        notPrime[cut] = true;
                    }
                }
            }
        }

        return count;
    }
}