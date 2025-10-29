class Automorphoic
{
	
    public static boolean isAutomorphic(int n)
	{
        int square = n * n;
        int temp = n;
        int pow10 = 1;

        
        while (temp > 0) {
            pow10 *= 10;
            temp /= 10;
        }

        return square % pow10 == n;
    }

    public static void main(String[] args) {

        int[] testNumbers = {5, 6, 25, 76, 13, 625};

        for (int n : testNumbers) {
            if (isAutomorphic(n)) {
                System.out.println(n + " is Automorphic");
            } else {
                System.out.println(n + " is not Automorphic");
            }
        }
    }


}