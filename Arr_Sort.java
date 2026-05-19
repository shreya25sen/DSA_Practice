import java.util.*;
public class Arr_Sort{
    public static int Sort(int arr1[],int n,int k,int x){
        int i=0;
        while(i<n){
            if(arr1[i]==x){
                return i;
            }
            i=i+Math.max(1,Math.abs(arr1[i]-x)/k);
        }
        System.out.println("not found");
        return -1;
    }
    public static void main(String args[]){
        int arr1[]={2, 4, 5, 7, 7, 6};
        int k= 2;
        int x= 1;
        int n=arr1.length;
        System.out.println("element "+x+" is found at "+Sort(arr1,n,k,x));
    }
}
