
// Approach-1: Mathematical Approach - Perfect Square Counting
// T.C: O(1)
// S.C: O(1)
//
// How to Solve:
// 1. Every bulb at position i is toggled once for each divisor of i.
// 2. Divisors normally occur in pairs: (d, i/d).
// 3. A perfect square has one unpaired divisor: its square root.
// 4. Therefore, only perfect-square positions remain ON.
// 5. Count perfect squares from 1 to n using floor(sqrt(n)).

class Solution {

    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}


// Approach-2: Binary Search - Integer Square Root
// T.C: O(log n)
// S.C: O(1)
//
// How to Solve:
// 1. We need the largest integer k satisfying k*k <= n.
// 2. Search for k in the range [0, n] using binary search.
// 3. If mid <= n/mid, mid is a valid answer; search right.
// 4. Otherwise, search left.
// 5. Avoid mid*mid to prevent integer overflow.

class Solution2 {

    public int bulbSwitch(int n) {
        int low = 0;
        int high = n;
        int answer = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (mid == 0 || mid <= n / mid) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return answer;
    }
}
