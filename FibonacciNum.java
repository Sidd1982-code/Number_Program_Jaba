import java.util.*;

public class FibonacciNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number ");
        int n = s.nextInt();
        isFabonacciNum(n);
    }

    public static int isFabonacciNum(int num) {

        if (num > 0) {
            int a = 0;
            int b = 1;
            System.out.println(a);

            if (num == 1) {
                System.out.println(a);
            } else if (num == 2) {
                System.out.println( b);
            } else {
                System.out.println( b + " ");
                for (int i = 1; i <= num; i++) {

                    int c = a + b;
 
                    System.out.println(c + " ");
                    a = b;
                    b=c;
                }
            }
        } else {
            System.out.println("invaild number");
        }
        return num;
    }
}

