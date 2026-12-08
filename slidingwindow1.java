import java.util.*;
public class slidingwindow1
{
    public static int sliding(int arr[],int k)
    {
        int s=0;
        for(int i=0;i<k;i++)
        {
            if(arr[i]<0)
            {
                s=arr[i];
            }
            break;
        }
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<0)
            {
                s=arr[i];
            }
        }
        return s;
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