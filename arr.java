import java.util.*;
public class arr{
    public static int large_st(int nos[]){
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for(int i=0;i<nos.length;i++){
            if(largest<nos[i]){
                largest=nos[i];
            }
            if(smallest>nos[i]){
                smallest=nos[i];
            }
        }
        System.out.println("Smallest:"+smallest);
        return largest;
    }

    public static int binary(int nos[],int key){
        int start=0, end=nos.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(nos[mid]==key){
                return mid;
            }
            if(nos[mid]<key){
                start=mid+1;
            }
            else{
                start=mid-1;
            }
        }
        return -1;
    }


    public static void pairArr(int nos[]){
        int tp=0;
        for(int i=0;i<nos.length;i++){
            int curr=nos[i];
            for(int j=i+1;j<nos.length;j++){
                System.out.print("("+curr+","+nos[j]+")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("total no. of pairs= "+tp);
       
    }

    public static void subArr(int nos[]){
        for(int i=0;i<nos.length-1;i++){
            int start=i;
            for(int j=i;j<nos.length-1;j++){
                int end=j;
                for(int k=start;k<=end;k++){
                    System.out.print(nos[k]+" ");
                }     
                System.out.println();
            }
            System.out.println();
        }
    }

    public static int trapRain(int height[]){
        int n=height.length;
        int leftMax[]=new int[n];
        leftMax[0]=height[0];

        for(int i=1;i<n;i++){
            leftMax[i]=Math.max(height[i],leftMax[i-1]);
        }
        int rightMax[]=new int[n];
        rightMax[n-1]=height[n-1];

        for(int i=n-2;i>=0;i--){
            rightMax[i]=Math.max(height[i],rightMax[i+1]);
        }
        int trappedRain=0;
        for(int i=0;i<n;i++){
            int waterLevel=Math.min(leftMax[i],rightMax[i]);
            trappedRain+=waterLevel-height[i];
        }
        return trappedRain;

    }

    public static int  buy_stocks(int price[]){
        int buyPrice=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<price.length-1;i++){
            if(buyPrice<price[i]){
                int profit=price[i]-buyPrice;
                maxProfit=Math.max(maxProfit,profit);
            }else{
                buyPrice=price[i];
            }
        }
        return maxProfit;
    }
    public static void main(String args[]){
        int nos[]={1,2,3,6,5};
        int height[]={4,2,0,6,3,2,5};
        int price[]={7,1,5,3,6,4};
        int key=6;
        //large_st(nos);
        System.out.println("largest value is: "+large_st(nos));
        System.out.println("ans for binary search:"+binary(nos,key));
        pairArr(nos);
        subArr(nos);
        System.out.println(trapRain(height));
        System.out.println(buy_stocks(price));
    }
}
        

        
    
