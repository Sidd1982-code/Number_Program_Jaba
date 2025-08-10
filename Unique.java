import java.util.*;
public class Unique {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter number : ");
        int num = s.nextInt();



    }
    public static boolean isUniqueNumber(int n){
        while(n>0){
            int temp = n;
            int r1 = n%10;
            temp=temp/10;
            while (temp>0) {
                int r2 = temp%10;
                if(r1==r2){
                    return false;
                }
               temp/=10;
            }
            n/=10;
        }
        return true;
    }
}
