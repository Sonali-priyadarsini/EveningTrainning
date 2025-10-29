public class HarshadNumber1 {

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
        return sum != 0 && n % sum == 0;
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 200;  // you can change the range here

        System.out.println("Harshad Numbers between " + start + " and " + end + ":");

        for (int i = start; i <= end; i++) {
            if (isHarshad(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
