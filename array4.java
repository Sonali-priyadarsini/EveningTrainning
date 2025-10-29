class array4
{
    public static void main(String args[]){
        int[]arr={1,2,3,4,5};
        int small=arr[0];
        int n=arr.length;
        System.out.println("smallest is:  ");
        for(int i=1;i<n;i++){
           if(arr[i]<small)
           {
            small=arr[i];
           }
         }
          System.out.println(small);
        }
       
    }
