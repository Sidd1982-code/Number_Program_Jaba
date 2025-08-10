import java.util.*;
public class Neon {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("it is a neon number ");
        int num = s.nextInt();
        if(isNeon(num)){
            System.out.println("it is a neon number");
        }else{
            System.out.println("it is a not a neon number");
        }

    }
    public static boolean isNeon(int n ){
        int temp=n;
        int squr=n*n;
        int sum=0;
        while (squr>0) {
            int r = squr%10;
            sum+=r;
            squr/=10;
        }
        return(n==sum);
    }
}
