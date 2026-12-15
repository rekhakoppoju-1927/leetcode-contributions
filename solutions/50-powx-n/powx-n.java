class Solution {
    public double myPow(double x, int n) {
        long power = n;
        double result = 1.0;

        if (power < 0) {
            power = -power;
        }

        while (power > 0) {
            if (power % 2 == 1) {
                result *= x;
            }

            x *= x;
            power /= 2;
        }

        if (n < 0) {
            return 1.0 / result;
        }

        return result;
    }
}