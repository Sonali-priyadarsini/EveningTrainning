public class AutomorphicRange {

    // Function to check if a number is automorphic
    public static boolean isAutomorphic(int n) {
        int square = n * n;
        int temp = n;
        int pow10 = 1;

        // find 10^digits
        while (temp > 0) {
            pow10 *= 10;
            temp /= 10;
        }

        return square % pow10 == n;
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 1000; // you can change the range here

        System.out.println("Automorphic Numbers between " + start + " and " + end + ":");

        for (int i = start; i <= end; i++) {
            if (isAutomorphic(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
