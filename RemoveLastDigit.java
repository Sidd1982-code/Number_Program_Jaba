import java.util.*;
public class RemoveLastDigit {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number ");
        int num = s.nextInt();

        int removeLastDigit =  num /10;
        System.out.println("Removed last digit = "+removeLastDigit);
    }
}
