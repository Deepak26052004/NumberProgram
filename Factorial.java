import java.util.Scanner;

public class Factorial {
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter Number: ");
        long n=sc.nextLong();
        long res=1;
        for(long i=n;i>=2;i--) res*=i;
        System.out.println(n+"->"+res);
    }
}
