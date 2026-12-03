
class Solution {

    // Approach-1 (Single Pass + State Tracking)
    // T.C: O(n)
    // S.C: O(1)
    public boolean checkString(String s) {
        boolean seenB = false;

        for (char ch : s.toCharArray()) {
            if (ch == 'b') {
                seenB = true;
            } else if (seenB) {
                return false;
            }
        }

        return true;
    }
}

// Approach-2 (Find First 'b' + Check Remaining Characters)
// T.C: O(n)
// S.C: O(1)
class Solution2 {
    public boolean checkString(String s) {
        int firstB = s.indexOf('b');

        if (firstB == -1) {
            return true;
        }

        for (int i = firstB; i < s.length(); i++) {
            if (s.charAt(i) == 'a') {
                return false;
            }
        }

        return true;
    }
}

// Approach-3 (Last 'a' Index + First 'b' Index)
// T.C: O(n)
// S.C: O(1)
class Solution3 {
    public boolean checkString(String s) {
        int lastA = s.lastIndexOf('a');
        int firstB = s.indexOf('b');

        return lastA == -1 || firstB == -1 || lastA < firstB;
    }
}
