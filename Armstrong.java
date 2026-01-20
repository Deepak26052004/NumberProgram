public class Armstrong {
    public static void main(String[] args) {
        int n=1634; // 153/10=15 153%10=3
        int temp=n;
        int temp2=n;
        int c=0;//c=3
        int sum=0;
        while(n>0){ //124>0 //12>0 //1>0 0>0
            n=n/10; //n=124/10=>12 12/10=1 1/10=0
            c++;
        }
        while (temp>0) { //153
            sum+=Math.pow(temp%10, c); //(3,3)=>27
            temp=temp/10;
        }
        System.out.println("Sum: "+sum);
        System.out.println(temp2==sum);
    }
}
