import java.util.*;
public class EvenNum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("enter the number1 : ");
        int num1 = s.nextInt();

        System.out.print("Enter the number2 : ");
        int num2 = s.nextInt();

        if(num1<num2){
            for(int i = num1 ; i < num2 ; i++){
                if(i%2==0){
                    System.out.println(i);
                }
            }
        }else if(num2 < num1){
            for(int j = num2 ; j< num1;j++){
                if(j%2==0){
                    System.out.println(j);
                }
            }
        }else{
            System.out.println("not a even number");
        }
    }
}
