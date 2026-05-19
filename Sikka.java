import java.util.*;
import java.util.Arrays;
public class Sikka{
    public static void main(String args[]){
        Integer coins[]={1,2,5,10,20,50,100,500,2000};
        Arrays.sort(coins,Comparator.reverseOrder());
        int countCoin=0;
        int amt=590;
        ArrayList<Integer> ans= new ArrayList<>();
        for(int i=0;i<coins.length;i++){
            if(coins[i]<=amt){
                while(coins[i]<=amt){
                    countCoin++;
                    ans.add(coins[i]);
                    amt=amt-coins[i];
                }
            }
        }
        System.out.println("Total min no. of coins used= "+countCoin);
    
        for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i)+" ");
        }
        System.out.println();
    }
}
