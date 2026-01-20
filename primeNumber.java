import java.util.Scanner;

public class primeNumber {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter Number: ");
        int n=sc.nextInt();
        if(isPrime(n)){
            System.out.println("Prime Number");
        }
        else{
            System.out.println("Not a prime");
        }
        
    }
    public static boolean isPrime(int n){
            if(n<=1) return false;
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0) return false;
            }
            return true;
        }
}
