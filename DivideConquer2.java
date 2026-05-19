public class DivideConquer2{
    public static int search(int arr[],int tar,int si,int ei){
        if(si>ei){
            return -1;
        }
        int mid=si+(ei-si)/2;
        //case FOUND
        if(arr[mid]==tar){
            return mid;
        } 
        //mid on l1
        if(arr[si]<=arr[mid]){
            if(arr[si]<=tar && tar<=arr[mid]){
                return search(arr,tar,si,mid-1);
            }
            else{
                return search(arr,tar,mid+1,ei);
            }
        }
        else{
            if(arr[mid]<=tar && tar<=arr[ei]){
                return search(arr,tar,mid+1,ei);
            }else{
                return search(arr,tar,si,mid-1);
            }
        }            
    }
    public static void rev(int arr[]){
        int first=0;int last=arr.length-1;
        while(first<last){
            int temp=arr[last];
            arr[last]=arr[first];
            arr[first]=temp;
            first++;
            last--;
        }
    }
    public static void main(String args[]){
        int arr[]={4,5,6,7,0,1,2};
        int target=0;
        int tarIdx=search(arr,target,0,arr.length-1);
        System.out.println(tarIdx);
        rev(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");        
        }
        System.out.println();
       
    }
}
