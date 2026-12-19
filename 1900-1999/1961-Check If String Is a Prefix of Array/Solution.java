
import java.util.*;

class Solution {

    // Approach-1 (Direct Character-by-Character Matching)
    // T.C: O(M), where M = s.length()
    // S.C: O(1)

    public boolean isPrefixString(String s, String[] words) {
        int j = 0;
        int m = s.length();

        for (String word : words) {

            for (int i = 0; i < word.length(); i++) {

                if (j == m || s.charAt(j) != word.charAt(i)) {
                    return false;
                }

                j++;
            }

            // The complete prefix must end at a word boundary.
            if (j == m) {
                return true;
            }
        }

        return false;
    }
}


// Approach-2 (StringBuilder + Incremental Concatenation)
// T.C: O(M + L), where L is the length of the final appended word
// S.C: O(M + L)

class Solution2 {

    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {

            sb.append(word);

            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }

            if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
