import java.util.*;
public class Heap5{
    static class Pair implements Comparable<Pair>{
        int val;
        int indx;

        public Pair(int val,int indx){
            this.val=val;
            this.indx=indx;
        }
        @Override
        public int compareTo(Pair p2){
            //ascending
            //return this.val-p2.val;

            //descending
            return p2.val-this.val;
        }
    }
    public static void main(String args[]){
        int arr[]={1,3,-1,-3,5,3,6,7};
        int kk=3; //window size
        int res[]=new int[arr.length-kk+1];

        PriorityQueue<Pair>pq=new PriorityQueue<>();

        //1st window
        for(int i=0;i<kk;i++){
            pq.add(new Pair(arr[i], i));

        }
        res[0]=pq.peek().val;

        for(int i=kk;i<arr.length;i++){
            while(pq.size()>0 && pq.peek().indx<=(i-kk)){
                pq.remove();
            }
            pq.add(new Pair(arr[i], i));
            res[i-kk+1]=pq.peek().val;
        }
        for(int i=0;i<res.length;i++){
            System.out.println(res[i]);
        }
            
        
    }

}