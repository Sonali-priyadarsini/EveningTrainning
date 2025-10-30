public class MaxConsecutive {
    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 0, 0, 1, 0, 0, 1, 1, 1,0,0,0,0,0};

        int maxCount0 = 0;  
        int maxCount1 = 0;  
        int count = 1;     
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
               
                if (arr[i-1 ] == 0)
                    maxCount0 = Math.max(maxCount0, count);
                else
                    maxCount1 = Math.max(maxCount1, count);

                count = 1;
        }

        
        if (arr[arr.length - 1] == 0)
            maxCount0 = Math.max(maxCount0, count);
        else
            maxCount1 = Math.max(maxCount1, count);

        System.out.println( maxCount0);
        System.out.println( maxCount1);
    }
}
}