import java.util.*;
public class IsBuzzNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = s.nextInt();
        if(isBuzzNum(num)){
            System.out.println(num+"is a buzz number");
        }else{
            System.out.println(num+"is not a buzz number");
        }
    }
    public static boolean isBuzzNum(int n){
        return(n%10==7||n%7==0);
    }
}
