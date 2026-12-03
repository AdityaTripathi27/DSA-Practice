class Solution {
    public int divide(int dividend, int divisor) {

        if(dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        boolean negative = (dividend < 0) != (divisor < 0);

        long count = 0;

        while(a >= b) {

            long temp = b;
            long c = 1;

            while(a >= (temp << 1)) {
                temp = temp << 1;
                c = c << 1;
            }

            a = a - temp;
            count = count + c;
        }

        if(negative) {
            count = -count;
        }

        return (int)count;
    }
}