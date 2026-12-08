import java.util.*;
public class same{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the first array:");
        int n1=sc.nextInt();
        //int[] arr1=new int[n1];
        System.out.println("Enter the size of the second array:");
        int n2=sc.nextInt();
        int sum1=0,sum2=0;
        //int[] arr2=new int[n2];
        if(n1==n2)
        {
            for(int i=0;i<n1;i++)
            {
                System.out.println("Enter the " + (i+1) + " element of the first array:");
                //arr1[i]=sc.nextInt();
                sum1+=sc.nextInt();

            }
            for(int j=0;j<n2;j++)
            {
                System.out.println("Enter the " + (j+1) + " element of the second array:");
               // arr2[j]=sc.nextInt();
               sum2+=sc.nextInt();
            }
           // int sum1=0;
            //int sum2=0;
           /*  for(int element1:arr1)
            {
                sum1+=element1;
            }
            for(int element2:arr2)
            {
                sum2+=element2;
            }*/
            if(sum1==sum2)
            {
                System.out.println("Same");
            }
            else
            {
                System.out.println("Not Same");
            }
        }
        else
        {
            System.out.println("Not Same");
        }
    }
}