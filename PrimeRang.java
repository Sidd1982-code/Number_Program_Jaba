import java.util.*;
public class PrimeRang {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number1 :");
        int  num1 = s.nextInt();

        System.out.print ("Enter number2 :");
        int num2 = s.nextInt();
        int count1=0;
        int count = 0;

        if(num1 < num2){
            for(int i = num1;i <= num2;i++){
                for(int j = 2;j<=i/2;j++){
                    if(i%j==0){
                        count++;
                        break;
                    }
                }
            }
        }else if(num2 < num1){
            for(int n = num2;n<=num1;n++){
                for(int k =2;k*k<n;k++){
                    if(n%k==0){
                        count1++;
                        break;
                    }
                }
            }
        }else if(count==0||count1==0){
            System.out.println("this is not a prime");
        }else{
            System.out.println("invaild number");
        }
    }
}
