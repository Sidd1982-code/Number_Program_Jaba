import java.util.*;
public class StrongNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num=s.nextInt();
        if(isStrongNum(num)){
            System.out.println("is a Strong number : "+num);
        }else{
            System.out.println("is not a strong number : "+num);
        }

    }
    public static boolean isStrongNum(int n){
        int temp = n;
        int sum=0;
        while(n>0){
            int rem = n%10;
            int fact = 1;
            for(int i =1;i<=rem;i++){
                fact*=i;
            }
            sum+=fact;
            n/=10;
        }
        return (sum == temp);
    }
}
