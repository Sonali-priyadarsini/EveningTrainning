public class StrongNumberRange {

    // Function to compute factorial (optimized with precomputed values)
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Function to check if a number is Strong
    public static boolean isStrong(int n) {
        int sum = 0, temp = n;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        return sum == n;
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 100000;  // You can change the range here

        System.out.println("Strong Numbers between " + start + " and " + end + ":");

        for (int i = start; i <= end; i++) {
            if (isStrong(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
