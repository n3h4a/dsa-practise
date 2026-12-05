/*
 * Perfect Number
 * Pattern : Math
 * Approach: Sum divisor pairs (i, num / i) for i up to sqrt(num), counting a
 *           square root once, and compare with num.
 * Time    : O(sqrt(n))
 * Space   : O(1)
 */
class Solution {
    public boolean checkPerfectNumber(int num) {
        if( num <= 1) {
            return false;
        }
        int sum = 1;
        for( int i = 2 ; i*i <= num ; i++){
            if( num % i == 0){
                if( i * i == num){
                    sum += i;
                }else {
                    sum += i + ( num / i);
                }
            }
        }
        return sum == num;
    }
}