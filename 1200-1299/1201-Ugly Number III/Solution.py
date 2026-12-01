
from math import gcd

class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:

        def lcm(x, y):
            return (x // gcd(x, y)) * y

        ab = lcm(a, b)
        ac = lcm(a, c)
        bc = lcm(b, c)
        abc = lcm(ab, c)

        def count_ugly(x):
            return (
                x // a + x // b + x // c
                - x // ab - x // ac - x // bc
                + x // abc
            )

        low, high = 1, 2_000_000_000

        while low < high:
            mid = low + (high - low) // 2

            if count_ugly(mid) >= n:
                high = mid
            else:
                low = mid + 1

        return low
