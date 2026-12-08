import java.util.*;
public class qsort
{
    public static void Quick(int arr[],int start,int end)
    {
        if(start<end)
        {
            int pivot=sort(arr,start,end);
            Quick(arr,start,pivot-1);
            Quick(arr,pivot+1,end);
        }
    }
    public static int sort(int arr[],int start,int end)
    {
        int mid=(start+end)/2;
        int pivot=arr[mid];
        swap(arr,mid,end);
        int left=start,right=end-1;
        while(left<=right)
        {
            while(left<=right && arr[left]<pivot)
            {
                left++;
            }
            while(left<=right && arr[right]>pivot)
            {
                right++;
            }
            if(left<=right)
            {
                swap(arr,left,right);
                left++;
                right--;
            }
        }
        swap(arr,left,end);
        return left;
    }
    public static void swap(int arr[],int start,int end)
    {
        int temp=arr[start];
        arr[start]=arr[end];
        arr[end]=temp;
    }
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int start=0,end=n-1;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.nextInt();
        }
        Quick(arr,start,end);
        System.out.println(Arrays.toString(arr));
    }
}