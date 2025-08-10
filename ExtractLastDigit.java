import java.util.*;
public class ExtractLastDigit{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Number");
        int num = s.nextInt();

        int last_Digit = num % 10;

        System.out.println("Last Digit = "+last_Digit);
    }
}