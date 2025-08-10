import java.util.*;
public class TechNum {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        System.out.print("enter the number : ");
        int num = s.nextInt();
        if(isTechNum(num)){
            System.out.println("it s a tech number");
        }else{
            System.out.println("not a tech number ");
        }

    }
    public static boolean isTechNum(int n){
        int temp = n;
        int count=0;
        
        while (temp>0) {
            count++;
            temp/=10;
        }
        if(count%2!=0){
            return false;
        }
            int div = 1;
            for(int i = 1;i<=count/2;i++){
                div*=10;
            }
                int last_half=n%div;
                int frist_half=n/div;

                int squr=(frist_half+last_half)*(frist_half+last_half);
                return(squr==n);
            
        
    }
}
