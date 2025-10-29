public class StrongNumber {

    // Function to compute factorial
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
        // Test numbers
        int[] testNumbers = {1, 2, 145, 40585, 123};

        for (int n : testNumbers) {
            if (isStrong(n)) {
                System.out.println(n + " is a Strong Number");
            } else {
                System.out.println(n + " is NOT a Strong Number");
            }
        }
    }
}
