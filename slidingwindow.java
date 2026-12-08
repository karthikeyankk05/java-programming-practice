import java.util.*;
public class slidingwindow
{
    public static int sliding(int arr[],int k)
    {
        int sum=0;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<k;i++)
        {
            sum+=arr[i];
        }
        for(int i=k;i<arr.length;i++)
        {
            sum=sum-arr[i-k]+arr[i];
            if(sum>max)
            {
                max = sum;
            }
        }
        return max;
    }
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
        System.out.println(sliding(arr,3));
    }
}