import java.util.*;
public class SumNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number =");
        int num = s.nextInt();
         int sum = 0;
        while (num > 0) {
            int last_Digit = num % 10;
            sum+=last_Digit;
            num/=10;
        }
         System.out.println(sum);
    }

}
