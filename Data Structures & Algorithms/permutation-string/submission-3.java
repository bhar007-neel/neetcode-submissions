

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        // A longer string cannot fit inside a shorter string.
        if (s1.length() > s2.length()) {
            return false;
        }

        // Each position stores how many times a letter appears.
        // Index 0 = a, index 1 = b, ... index 25 = z.
        int[] target = new int[26]; // Counts for s1.
        int[] window = new int[26]; // Counts for the current part of s2.

        // Every part we check must have the same length as s1.
        int size = s1.length();

        // Build the counts for:
        // 1. All letters in s1.
        // 2. The first 'size' letters in s2.
        for (int i = 0; i < size; i++) {
            target[s1.charAt(i) - 'a']++;
            window[s2.charAt(i) - 'a']++;
        }

        // Same letter counts means we found a permutation.
        if (Arrays.equals(target, window)) {
            return true;
        }

        // 'right' is the position of the next letter entering the window.
        for (int right = size; right < s2.length(); right++) {

            // Include the new letter on the right.
            char entering = s2.charAt(right);
            window[entering - 'a']++;

            // Remove the old letter on the left.
            // It is 'size' positions behind the entering letter.
            char leaving = s2.charAt(right - size);
            window[leaving - 'a']--;

            // Check whether the updated window matches s1.
            if (Arrays.equals(target, window)) {
                return true;
            }
        }

        // We checked every window and found no match.
        return false;
    }
}