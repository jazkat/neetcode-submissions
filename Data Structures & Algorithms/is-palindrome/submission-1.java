class Solution {
    public boolean isPalindrome(String input) {
        // strip non-alphanumeric and set case to lower
        input = input.toLowerCase();
        input = input.replaceAll("[^a-z0-9]", "");

        int length = input.length();
        for (int i = 0; i < length / 2; i++) {

            if (input.charAt(i) != input.charAt(length - i - 1)) {
                return false;
            }
        }
        return true;
    }
}
