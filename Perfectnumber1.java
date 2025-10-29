class Perfectnumber1
{
    // Function to check if a number is perfect
    public static boolean isPerfect(int n) {
        if (n <= 1) return false; // 1 is not considered perfect
        int sum = 1; // 1 is always a divisor

        // check divisors up to sqrt(n)
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n / i) {
                    sum += n / i;
                }
            }
        }

        return sum == n;
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 10000;

        System.out.println("Perfect numbers between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            if (isPerfect(i)) {
                System.out.println(i);
            }
        }
    }


}