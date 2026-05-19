import java.util.*;
public class fibo{
    public static int calcpower(int x,int n){
        if(x==0){
            return 0;
        }
        if(n==0){
            return 1;
        }
        int calP=calcpower(x,n-1);
        int calP1=x*calP;
        return calP1;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int n=sc.nextInt();
        int ans=calcpower(x,n);
        System.out.println(ans);
    }
}

    