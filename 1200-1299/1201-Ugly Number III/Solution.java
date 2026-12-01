
class Solution {
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long count(long x, long a, long b, long c,
                       long ab, long ac, long bc, long abc) {
        return x / a + x / b + x / c
             - x / ab - x / ac - x / bc
             + x / abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {
            long mid = low + (high - low) / 2;

            long total = count(
                mid, a, b, c, ab, ac, bc, abc
            );

            if (total >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
