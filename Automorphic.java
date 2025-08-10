import java.util.*;
public class Automorphic {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = s.nextInt();
        if(isAutomorphicNum(num)){
            System.out.println("Is a Automorphic Number");
        }else{
            System.out.println("is not Automorphic number");
        }
    }
    public static boolean isAutomorphicNum(int n){
        int temp=n;
        int count =0;
        while (temp>0) {
            count++;
            temp=temp/10;
        }
        int squr=n*n;
        int div = 1;
        for(int i =1;i<=count;i++){
            div*=10;
        }
        return (squr%div==n);
    }
}
