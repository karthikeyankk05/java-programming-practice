import java.util.*;
public class arprefix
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
        int[] arr1=new int[n];
        arr1[0]=arr[0];
        for(int i=1;i<n;i++)
        {
            arr1[i]=arr[i]+arr1[i-1];   
        }
        System.out.println("Result:");
        for(int ele:arr1)
        System.out.print(ele + " ");
    }
}