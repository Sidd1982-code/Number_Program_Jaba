import java.util.Scanner;

public class ReverseNum {
    public static void main(String[] args) {
       Scanner s = new Scanner(System.in);
       System.out.print("Enter a number:");
       int num = s.nextInt();

       if(num>0){
        System.out.println("Reversed number : ");
        isReversedNum(num);
       }else{
        System.out.println("not a vaild number");
       }
    }
    public static int isReversedNum(int n){
        int rev=0;
        while (n>0) {
            int rs = n%10;
            rev = rev *10+rs;
            n/=10;
        }
        System.out.println(rev);
      return rev;
    }
}
