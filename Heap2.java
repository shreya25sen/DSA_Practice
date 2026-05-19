import java.util.*;
public class Heap2{
    public static void heapify(int arr[],int i,int size){ // acc to max heap
        int left=2*i+1;
        int right=2*i+2;
        int maxIndx=i;

        if(left<size && arr[left]>arr[maxIndx]){
            maxIndx=left;
        }
        if(right<size && arr[right]>arr[maxIndx]){
            maxIndx=right;
        }
        if(maxIndx!=i){
            //swap
            int temp=arr[i];
            arr[i]=arr[maxIndx];
            arr[maxIndx]=temp;

            heapify(arr,maxIndx,size);
        }

    }
    public static void heapSort(int arr[]){
        //step1-- build max heap
        int n=arr.length;
        for(int i=n/2;i>=0;i--){
            heapify(arr,i,n);
        }

        //step2--push largest at end
        for(int i=n-1;i>0;i--){
            //swap(largest first with last)
            int temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;
            heapify(arr,0,i);
        }
    }
    public static void main(String args[]){
        int arr[]={1,2,4,5,3};
        heapSort(arr);
        
        //print
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        //cutting ropes
        int ropes[]={2,3,3,4,6};
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(int i=0;i<ropes.length;i++){
            pq.add(ropes[i]);
        }
        int cost=0;
        //will run untill the pq contains only 1 element
        while(pq.size()>1){
            int min=pq.remove();
            int min2=pq.remove();
            cost+=min+min2;
            pq.add(min+min2);
        }
        System.out.println("Cost of connecting n ropes= "+cost);

        //weakest soldier
       
    }
}