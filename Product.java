import java.util.Scanner;
public class Product {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = s.nextInt();
        int product = 1;
        while(num > 0){
            int last_Digit = num % 10;
            product*=last_Digit;
            num/=10;
        }
        System.out.println(product);
    }
}
