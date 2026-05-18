public class arrayexcep {
    public static void main(String args[])
    {
        int a[]={1,4,5,0,8};
        try {
            int c=a[2]/a[3];
            int t=a[10];
            System.out.println("Result is "+c);
            System.out.println("value of t is"+t);
            System.out.println("End of try block");
        } 
         catch (ArithmeticException e) {
            System.out.println("Exception caught in catch block");
        }
            catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println("Array index exception caught");
            }
         catch(Exception e)
         {
            System.out.println("Parent exception caught");
         }
         
    }
}



