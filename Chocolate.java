import java.util.*;
import java.util.Arrays;
public class Chocolate{
    public static void main(String args[]){
        int n=4,m=6;
        Integer costVer[]={2,1,3,1,4};
        Integer costHor[]={4,1,2};

        Arrays.sort(costVer,Collections.reverseOrder());
        Arrays.sort(costHor,Collections.reverseOrder());

        int h=0,v=0;// which horizontal or vertical cut we are doing(pointer)
        int hp=1,vp=1;//piece count after the cuts are made
        int cost=0;

        while(h<costHor.length && v<costVer.length){
            if(costVer[v]<=costHor[h]){//horizontal cost is made
                cost+= (costHor[h] * vp);
                hp++;
                h++;
            }else{//vertical cut
                cost+=(costVer[v]* hp);
                vp++;
                v++;
            }
        }
        //for leftover horizontal cuts
        while(h<costHor.length){
            cost+=(costHor[h]*vp);
            hp++;
            h++;
        }
        //for leftover vertical cuts
        while(v<costVer.length){
            cost+=(costVer[v]*hp);
            vp++;
            v++;
        }
        System.out.println("min cost of cuts= "+cost);

    }
}