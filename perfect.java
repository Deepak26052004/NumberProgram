public class perfect {
    public static void main(String[] args) {
        int n=6;
        int s=0;
        for(int i=1;i<=n/2;i++){
            if(n%i==0){
                System.out.println(i);
                s+=i;
            }
        }
        System.out.println(s==n);
    }
}
