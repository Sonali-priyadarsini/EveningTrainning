class array3
{
    public static void main(String args[]){
        int[]arr={1,2,3,4,5};
        int lar=arr[0];
        int n=arr.length;
        System.out.println("largest is:  ");
        for(int i=1;i<n;i++){
           if(arr[i]>lar)
           {
            lar=arr[i];
           }
         }
          System.out.println(lar);
        }
       
    }
