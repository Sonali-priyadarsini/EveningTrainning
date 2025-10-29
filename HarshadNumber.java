 class HarshadNumber {

    // Function to calculate sum of digits
    public static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // Function to check if number is Harshad
    public static boolean isHarshad(int n) {
        int sum = digitSum(n);
        return n % sum == 0;
    }

    public static void main(String[] args) {
        // Test numbers
        int[] numbers = {18, 21, 19, 20, 12};

        for (int n : numbers) {
            if (isHarshad(n)) {
                System.out.println(n + " is a Harshad Number");
            } else {
                System.out.println(n + " is NOT a Harshad Number");
            }
        }
    }
}
