import java.util.*;
public class NthPrimeNum {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("enter the number");
        int n = s.nextInt();
        int nthPrime = nthPrimeNum(n);
        System.out.println(n + "th prime number is: " + nthPrime);
    }
    public static int nthPrimeNum(int num ){
        int count = 0;
        int number =1;
        while (count<num) {
            number++;
            boolean flag=true;
            for(int i = 2;i<=number/2;i++){
                if(number%i==0){
                    flag=false;
                    break;
                }
            }
            if(flag){
                count++;
            }
        }
        System.out.println(num + " th "+"prime number " );
        return number;
    }
}
