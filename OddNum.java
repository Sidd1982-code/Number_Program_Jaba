import java.util.*;
public class OddNum {
    public static void main(String[] args) {
         Scanner s = new Scanner(System.in);
         System.out.println("enter number num1 : ");
         int num1 = s.nextInt();

         System.out.println("enter number num2 : ");
         int num2 = s.nextInt();

         if(num1 < num2 ){
            for(int j = num1; j<=num2;j++){
                if(j % 2 != 0){
                    System.out.println(j);
                }
            }
         }else if(num2 < num1){
            for(int i = num2;i<num1;i++){
                if(i % 2 != 0){
                }
            }
         }else{
            System.out.println("not a odd number ");
         }
    }
}
