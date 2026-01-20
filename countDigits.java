public class countDigits {
    public static void main(String[] args) {
        int n=1244567;
        int c=0;//c=3
        while(n>0){ //124>0 //12>0 //1>0 0>0
            n=n/10; //n=124/10=>12 12/10=1 1/10=0
            c++;
        }
        System.out.println(c);
    }
}
