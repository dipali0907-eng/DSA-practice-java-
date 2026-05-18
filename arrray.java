public class arrray {
    public static void main(String args[]) 
    {
        int arr[]={3,9,7,8,12,6,15,5,4,10};
        int temp[]=new int[arr.length];
        for(int i=1;i<arr.length;i++)
        {
            temp[i]=arr[i];
            temp[arr.length-2]=arr[0];
            System.out.println(temp[i]);
          
        }
        
    }
}
