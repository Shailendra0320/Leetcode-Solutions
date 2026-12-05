
// Approach-1 (Brute Force Simulation)
// T.C: O(n^2) worst case
// S.C: O(n)

class Solution {
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        StringBuilder str = new StringBuilder(s);

        while (true) {
            boolean removed = false;

            for (int i = 0; i < str.length() - 1; i++) {
                if (isConsecutive(str.charAt(i), str.charAt(i + 1))) {
                    str.delete(i, i + 2);
                    removed = true;
                    break;
                }
            }

            if (!removed) {
                return str.toString();
            }
        }
    }
}


// Approach-2 (Character Array Stack)
// T.C: O(n)
// S.C: O(n)

class Solution2 {
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        int n = s.length();

        char[] stack = new char[n];
        int top = 0;

        for (int i = 0; i < n; i++) {
            char current = s.charAt(i);

            if (top > 0 &&
                isConsecutive(stack[top - 1], current)) {

                top--;
            } else {
                stack[top++] = current;
            }
        }

        return new String(stack, 0, top);
    }
}


// Approach-3 (StringBuilder as Stack)
// T.C: O(n)
// S.C: O(n)

class Solution3 {
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        StringBuilder result = new StringBuilder();

        for (char current : s.toCharArray()) {

            if (result.length() > 0 &&
                isConsecutive(
                    result.charAt(result.length() - 1),
                    current
                )) {

                result.setLength(result.length() - 1);

            } else {
                result.append(current);
            }
        }

        return result.toString();
    }
}
