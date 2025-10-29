class array6
{
    public static void main(String args[]){
        int[]arr={1,2,3,4,5};
        int n=arr.length;
        int left=0;
        int right=n-1;
        int temp;
        while(left<right)
        {
            temp=arr[left];
            arr[right]=arr[left];
            arr[right]=temp;

            left++;
            right--;

        }
        System.out.println("after swapping");
        for (int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
      }
       
    }
