class swaparray
{
    public static void main(String args[])
    {
       
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("Original array:"+numbers);
       

       
        for (int i = 1; i < numbers.length; i += 2) {
            int temp = numbers[i];
            numbers[i] = numbers[i + 1];
            numbers[i + 1] = temp;

        }
        for (int i = 0; i < numbers.length - 1; i++){
            System.out.println(numbers [i]+ " ");
        }

    

    }

    
    
    }


    
