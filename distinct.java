import java.util.*;
public class distinct{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int count=1;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the "+(i+1)+ " element of the array:");
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i=0;i<n-1;i++)
        {
            if(arr[i]!=arr[i+1])
            {
                count++;
            }
        }
        System.out.println("There are " +count+ " distinct numbers");
    }
}