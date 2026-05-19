import java.util.ArrayList;
public class WaterContainer{      
    // public static int StoreWater(ArrayList<Integer>height){

    //     //brute-force-O(n2)
    //     int maxWater=0;

    //     for(int i=0;i<height.size();i++){
    //         for(int j=i+1;j<height.size();j++){
    //             int ht=Math.min(height.get(i),height.get(j));
    //             int width=j-i;
    //             int currWater=ht*width;
    //             maxWater=Math.max(currWater,maxWater);
    //         }
    //     }
    //     return maxWater;

    //two-pointer approach (optimized)--O(n) linear time complexity

    public static int StoreWater(ArrayList<Integer>height){
        int lp=0;
        int rp=height.size()-1;
        int maxWater=0;
        while(lp<rp){
            int ht=Math.min(height.get(lp),height.get(rp));
            int width=rp-lp;
            int currWater=ht*width;
            maxWater=Math.max(maxWater,currWater);

            //update lp,rp
            if(height.get(lp)<height.get(rp)){
                lp++;

            }else{
                rp--;
            }
        }
        return maxWater;
    }

   


    // }
    public static void main(String args[]){
        ArrayList<Integer>height=new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.print(StoreWater(height));
    }
}