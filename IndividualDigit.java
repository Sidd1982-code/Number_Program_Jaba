import java.util.*;
public class IndividualDigit {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("enter the number : ");
        int num = s.nextInt();

        while (num>0) {
            int last_Digit = num% 10;
            System.out.println(last_Digit);
            num=num/10;
        }
    }
}
