
class Solution {
public:

    // Approach-1 (Direct String Modification)
    // T.C: O(n)
    // S.C: O(1) auxiliary space

    string replaceDigits(string s) {
        for (int i = 1; i < s.size(); i += 2) {
            int shift = s[i] - '0';

            s[i] = s[i - 1] + shift;
        }

        return s;
    }
};

class Solution2 {
public:

    // Approach-2 (Build Result String)
    // T.C: O(n)
    // S.C: O(n)

    string replaceDigits(string s) {
        string result;

        for (char ch : s) {
            if (isdigit(ch)) {
                int shift = ch - '0';

                char previous = result.back();

                result.push_back(previous + shift);
            } else {
                result.push_back(ch);
            }
        }

        return result;
    }
};
