public class revNumber {
    public static void main(String[] args) {
        int n=1221,temp=n;
        int rev=0; //3
        while (n>0) { //123>0 //12>0 /1>0
            rev=(rev*10)+(n%10); //0+3=>3 30+2=>32 //320+1=>321
            n=n/10;//12 //1 //0
        }
        System.out.println(rev==temp);

    }
}
