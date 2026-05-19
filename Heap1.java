import java.util.*;
public class Heap1{
    static class Heap{
        ArrayList<Integer>arr=new ArrayList<>();
        public void add(int data){//O(log n)
            //add at last indx
            arr.add(data);
            int x=arr.size()-1; //x is child indx
            int par=(arr.size()-2)/2; //par is parent indx

            while(arr.get(x)<arr.get(par)){ //O(log n) //for max heap: while(arr.get(x)>arr.get(par))
                //swap
                int temp=arr.get(x);
                arr.set(x,arr.get(par));
                arr.set(par,temp);

                x=par;
                par=(x-1)/2;
            }
        }
        public int peek(){
            return arr.get(0);
        }
        public void heapify(int i){ //i is indx
            int left=2*i+1;
            int right=2*i+2;
            int minIndx=i; //for max heap:  int maxIndx=i;

            if(left<arr.size() && arr.get(minIndx)>arr.get(left)){ // for max heap: if(left<arr.size() && arr.get(minIndx)<arr.get(left))
                minIndx=left;
            }
            if(right<arr.size() && arr.get(minIndx)>arr.get(right)){ //for max heap: if(right<arr.size() && arr.get(minIndx)<arr.get(right))
                minIndx=right;
            }
            if(minIndx!=i){
                //swap
                int temp=arr.get(i);
                arr.set(i,arr.get(minIndx));
                arr.set(minIndx,temp);

                heapify(minIndx);
            }
        }
        public int remove(){
            int data=arr.get(0);
            //step1-swap first and last
            int temp=arr.get(0);
            arr.set(0,arr.get(arr.size()-1));
            arr.set(arr.size()-1,temp);
            //step2--delete last
            arr.remove(arr.size()-1);
            //step3--heapify
            heapify(0);
            return data;

        }
        public boolean isEmpty(){
            return arr.size()==0;
        }
    }
    public static void main(String args[]){
        Heap h=new Heap();
        h.add(3);
        h.add(4);
        h.add(1);
        h.add(5);

        while(!h.isEmpty()){
            System.out.println(h.peek());
            h.remove();
        }


    }
}