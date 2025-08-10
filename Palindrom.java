import java.util.*;
public class Palindrom {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = s.nextInt();

        if(isPalindrom(num)){
            System.out.println("Is a palindrom number");
        }else{
            System.out.println("It is not a Palindrom number");
        }
    }
    public static boolean isPalindrom(int n ){
        int temp = n;
        int rev =0;
        while (temp>0) {
            int digit=temp%10;
            rev=rev*10+digit;
            temp/=10;
        }
        return(rev==n);
    }
}
