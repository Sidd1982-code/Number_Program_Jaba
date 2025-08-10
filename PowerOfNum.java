import java.util.*;
public class PowerOfNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = s.nextInt();
        
        System.out.print("enter the power : ");
        int pow = s.nextInt();
         int power=1;
        for(int i = 1; i<=num;i++){
            power=power*pow;
        }
        System.out.println(power);
    }
}
