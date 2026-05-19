import java.util.*;
class TCSnqt{
    // public static int smallestEle(int [] arr){
    //     int min=arr[0];
    //     for(int i=1;i<arr.length;i++){
    //         if(min>arr[i]){
    //             min=arr[i];
    //         }
    //     }
    //     return min;
    // }
    
    public static void main(String args[]){
        // int arr[]={7,5,10,3,2};
        // System.out.println(smallestEle(arr));
        // String s="abcd";
        // System.out.println(s.length());
        // System.out.println(s.charAt(3));
        int n=5;
        int mul=1;
        for(int i=1;i<=n;i++){
            mul=mul*i;
        }
        System.out.println(mul);
        
        
    }
}