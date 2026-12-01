
class Solution {
private:
    long long gcd(long long a, long long b) {
        while (b != 0) {
            long long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    long long lcm(long long a, long long b) {
        return (a / gcd(a, b)) * b;
    }

    long long countUgly(
        long long x,
        long long a, long long b, long long c,
        long long ab, long long ac,
        long long bc, long long abc
    ) {
        return x / a + x / b + x / c
             - x / ab - x / ac - x / bc
             + x / abc;
    }

public:
    int nthUglyNumber(int n, int a, int b, int c) {
        long long ab = lcm(a, b);
        long long ac = lcm(a, c);
        long long bc = lcm(b, c);
        long long abc = lcm(ab, c);

        long long low = 1;
        long long high = 2000000000LL;

        while (low < high) {
            long long mid = low + (high - low) / 2;

            long long total = countUgly(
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
};
