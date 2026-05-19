import java.util.*;
import java.util.Arrays;
public class fractional_Knapsack{
    public static void main(String args[]){
        int val[]={60,100,120};
        int weight[]={10,20,30};
        int w=50;

        double ratio[][]=new double [val.length][2];
        //0th indx=ori indx and 1st indx=ratio

        for(int i=0;i<val.length;i++){
            ratio[i][0]=i;
            ratio[i][1]=val[i]/(double)weight[i];
        }

        //ascending order sort
        Arrays.sort(ratio, Comparator.comparingDouble(o->o[1]));

        int capacity=w;
        int finalVal=0;

        //but as we need sorted in descending order
        for(int i=ratio.length-1;i>=0;i--){

            int indx=(int)ratio[i][0];
            if(capacity>=weight[indx]){//include full item
                finalVal+=val[indx];
                capacity-=weight[indx];
            }else{
                //include fractional item
                finalVal+=(ratio[i][1]*capacity);
                capacity=0;
                break;
            }
        }
        System.out.println("final value= "+finalVal);
    }
}


