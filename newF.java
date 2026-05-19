import java.util.*;
public class newF{
    public static int friendPair(int n){
        if(n==1 || n==2){
            return n;
        }
        //single
        int fnm1=friendPair(n-1);
        //pair
        int fnm2=friendPair(n-2);
        int totPair=(n-1)*friendPair(n-2);

        int totWays=fnm1+totPair;

        return totWays;
    }
    
    public static void main(String args[]){
        //int n=3;
        System.out.println(friendPair(3));
    }
}
