import java.util.*;
public class XylemPhloemNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the number: ");
        int num = s.nextInt();
        if(isXylemPhloemNum(num)){
            System.out.println("It is a Xylem Number");
        }else{
            System.out.println("It is a Phloem Number");
        }

    }
    public static boolean isXylemPhloemNum(int n){
        int temp = n;
        int count=0;
            while (temp>0) {
            count++;
            temp/=10;
        }
        int outer_num_sum=0;
        int inner_num_sum =0;
        for(int i =1;i<=count;i++){
            int r = n%10;
            if(i==1||i==count){
                outer_num_sum+=r;
            }else{
                inner_num_sum+=r;
            }
            n/=10;
        }
        return(outer_num_sum==inner_num_sum);
    }
}
