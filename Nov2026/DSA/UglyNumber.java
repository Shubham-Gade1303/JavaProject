package Nov2026.DSA;


public  class UglyNumber{


    public int nthUglyNumber(int n, int a, int b, int c) {

        long left = 1;
        long right = 2000000000L;

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        while (left < right) {

            long mid = left + (right - left) / 2;

            long count = mid / a
                       + mid / b
                       + mid / c
                       - mid / ab
                       - mid / bc
                       - mid / ac
                       + mid / abc;

            if (count < n) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }



    public static void main(String[] args) {

        int n = 3;
        int  a = 2;
        int b = 3;
        int c = 5;
        UglyNumber obj = new UglyNumber();

        int result = obj.nthUglyNumber(n, a, b, c);
        System.out.println(result);
        
    }
}