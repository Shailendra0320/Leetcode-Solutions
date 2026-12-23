
#include <bits/stdc++.h>
using namespace std;

class Solution {

public:

    // Approach-1: Brute Force
    // T.C: O(n^2)
    // S.C: O(26) = O(1)

    long long appealSum(string s) {
        int n = (int)s.size();
        long long answer = 0;

        for (int left = 0; left < n; left++) {
            vector<int> freq(26, 0);
            int distinct = 0;

            for (int right = left; right < n; right++) {
                int index = s[right] - 'a';

                if (freq[index] == 0) {
                    distinct++;
                }

                freq[index]++;
                answer += distinct;
            }
        }

        return answer;
    }
};


// Approach-2: Contribution Counting + Last Occurrence
// T.C: O(n)
// S.C: O(26) = O(1)

class Solution2 {

public:

    long long appealSum(string s) {
        int n = (int)s.size();

        vector<int> last(26, -1);
        long long answer = 0;

        for (int i = 0; i < n; i++) {
            int index = s[i] - 'a';

            int previous = last[index];

            long long contribution =
                1LL * (i - previous) * (n - i);

            answer += contribution;

            last[index] = i;
        }

        return answer;
    }
};


// Approach-3: Dynamic Programming
// T.C: O(n)
// S.C: O(26) = O(1)

class Solution3 {

public:

    long long appealSum(string s) {
        vector<int> last(26, -1);

        long long endingAppeal = 0;
        long long answer = 0;

        for (int i = 0; i < (int)s.size(); i++) {
            int index = s[i] - 'a';

            endingAppeal += i - last[index];

            answer += endingAppeal;

            last[index] = i;
        }

        return answer;
    }
};
