import java.util.*;
public class Prime {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = s.nextInt();
        int count = 0;

        if(num == 0){
            System.out.println("Is invaild number");
        }
        else if(num == 1){
            System.out.println("co-prime number ");
        }else{
            for(int i = 2; i*i<=num/2;i++){
            if(num%i==0){
                count++;
                break;
            }
        }
        if(count == 0){
            System.out.println(num+"is a prime ");
        }else{
            System.out.println(num+"is not a prime");
        }
        }
    }
}
