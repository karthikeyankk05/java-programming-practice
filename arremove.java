import java.util.*;
public class arremove
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the position to remove the element:");
        int pos=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            if(i==pos-1)
            {
                continue;
            }
            else
            {
                System.out.print(arr[i] + " ");
            }
        }
    }
}