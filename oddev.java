import java.util.*;
public class oddev{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n = sc.nextInt();
        String s = Integer.toBinaryString(n);
        if(s.charAt(s.length()-1)=='0'){
            System.out.println("Even");
        }
        else System.out.println("Odd");
    }
}