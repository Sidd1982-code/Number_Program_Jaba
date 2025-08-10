import java.util.*;
public class SPY {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("enter the number : ");
        int num = s.nextInt();

    if(isSPY(num)){
        System.out.println("it is a SPY number..");
    }else{
        System.out.println("It is not a SPY number..");
    }
    }
    public static boolean isSPY(int n){
        int sum =0;
        int pro = 1;
        while (n>0) {
            int rem = n%10;
            sum+=rem;
            n=n/10;
        }
        while (n>0) {
            int rem =n%10;
            pro*=rem;
            n/=10;
        }
        return (sum == pro);
    }
}