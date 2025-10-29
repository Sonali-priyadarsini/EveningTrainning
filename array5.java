class array5
{
    public static void main(String args[]){
        int[]arr1={1,2,3,4,5};
        int j=0;
        int n=arr1.length;
        int[]arr2=new int[n];
        //int m=arr2.length;
        
        
        for(int i=n-1;i>0;i--){
          arr2[j]=arr1[i];
          j++;
        }
        for(int i=0;i<n;i++)
        {
           
            System.out.print(arr2[i]);

        }


         
        }
       
    }
