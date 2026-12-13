
class Solution {

    // Approach-1 (Direct Character Array Modification)
    // T.C: O(n)
    // S.C: O(n)

    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            int shift = chars[i] - '0';

            chars[i] = (char) (chars[i - 1] + shift);
        }

        return new String(chars);
    }
}

class Solution2 {

    // Approach-2 (StringBuilder)
    // T.C: O(n)
    // S.C: O(n)

    public String replaceDigits(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                int shift = ch - '0';

                char previous = result.charAt(result.length() - 1);

                result.append((char) (previous + shift));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
