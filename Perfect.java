
import java.util.*;
public class Perfect {
    public static void main(String[] args) {
     Scanner s = new Scanner(System.in);
     System.out.println("enter the number : ");
     int num = s.nextInt();
     if(isPerfect(num)){
        System.out.println("is a Perctect number");
     }else{
        System.out.println("Not a perfect number");
     }
    }
    public static boolean isPerfect(int n){
        int sum=0;
        for(int i =1;i<n;i++){
            if(n%i==0){
                sum+=i;
            }else{
                continue;
            }
        }
        return (sum == n);
    }
}
