class Solution {
    private boolean check(long k, long mid, long[] arr) {
        long cal = 0;
        for (int i = 0; i < 3; i++) {
            cal += mid / arr[i];
        }

        for (int i = 3; i < 6; i++) {
            cal -= mid / arr[i];
        }

        cal += mid / arr[6];

        return cal >= k;
    }

    private int findNumber(int num) {
        int ans = 1;
        
        if (num == 2) return 2;

        for (int i = 2; i * i <= num; i++) {
            boolean flag = true;
            while (num % i == 0) {
                if (flag) {
                    ans *= i;
                    flag = false;
                }
                num /= i;
            }
        }

        if (num > 2) ans *= num;

        return ans;
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long[] arr = new long[7];
        arr[0] = a;
        arr[1] = b;
        arr[2] = c;
        arr[3] = (a * 1L * b) / gcd(a, b);
        arr[4] = (b * 1L * c) / gcd(b, c);
        arr[5] = (a * 1L * c) / gcd(a, c);
        arr[6] = (arr[3] * c) / gcd((int)arr[3], c);

        long lo = 1;
        long hi = (long)1e18;
        long ans = -1;

        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            if (check(n, mid, arr)) {
                ans = mid;
                hi = mid - 1;
            } 
            else {
                lo = mid + 1;
            }
        }

        return (int)ans;
    }
}
