/*
 * Reverse Integer
 * Pattern : Math
 * Approach: Pop digits with % 10 and push them onto the result, checking for
 *           32-bit overflow before each multiply.
 * Time    : O(log x)
 * Space   : O(1)
 */
class Solution {
    public int reverse(int x) {
    int rev = 0;

    while (x != 0) {
        int digit = x % 10;
        x /= 10;

        if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && digit > 7))
            return 0;

        if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && digit < -8))
            return 0;

        rev = rev * 10 + digit;
    }

    return rev;
    }
}