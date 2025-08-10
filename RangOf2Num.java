import java.util.*;

public class RangOf2Num {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("enter the number1 : ");
        int num1 = s.nextInt();

        System.out.print("Enter number2 : ");
        int num2 = s.nextInt();
        if (num1 <= num2) {
            for (int i = num1; i < num2; i++) {
                System.out.println(i);
            }
        } else if (num2 <= num1) {
            for (int j = num2; num2 < num1; j++) {
                System.out.println(j);
            }
        } else {
            System.out.println("not a vaild number...");
        }

    }
}
