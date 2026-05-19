import java.util.*;
import java.util.Arrays;
public class Striver{
    public static int LargestEle(int arr[],int n){
        int max=arr[0];
        for(int i=1;i<n;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        return max;       
    }
    public static int secLargestEle(int arr[], int n){
        int largest=-1;
        int secondLargest=-1;
        for(int i=0;i<n;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
            if(arr[i]<largest && arr[i]>secondLargest){
                secondLargest=arr[i];
            }
        }
        return secondLargest;
    }
    public static int removeDup(int arr[], int n){
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(arr[i]);
        }
        int k=set.size();
        int j=0;
        for(int x:set){
            arr[j++]=x;
        }
        return k;
    }
    public static int[] removeZeros(int arr[], int n){
        int k=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                arr[k]=arr[i];
                k++;
            }
        }
        for(int j=k;j<n;j++){
            arr[j]=0;
        }

        return arr;
    }
    public static int [] rotateArr(int arr[], int n){
        int temp=arr[0];
        for(int i=1;i<n;i++){
            arr[i-1]=arr[i];
        }
        arr[n-1]=temp;
        return arr;
    }
    public static void rotatByK(int arr[], int k){
        k%=arr.length;
        int n=arr.length;
        reverse(arr, 0, n-1);
        reverse (arr, 0, k-1);
        reverse(arr, k, n-1);
    }
    public static void reverse(int arr[], int start, int end){
        while(start< end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }      
    }
    public static ArrayList <Integer> union(int arr1[], int arr2[], int n, int m){
        HashSet<Integer> set=new HashSet<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            set.add(arr1[i]);
        }
        for(int j=0;j<m;j++){
            set.add(arr2[j]);
        }
        for(int z:set){
            list.add(z);
        }
        return list;
    }
    public static int[] intersection(int arr1[],  int arr2[]){
        HashSet<Integer> set=new HashSet<>();
        ArrayList<Integer> l=new ArrayList<>();

        for(int i:arr1){
            set.add(i);
        }
        for(int i:arr2){
            if(set.contains(i)){
                l.add(i);
                set.remove(i);
            }
        }
        int arr[]=new int[set.size()];
        int c=0;
        for(int z:l){
            arr[c++]=z;
        }
        return arr;
    }
    public static int consqutiveOnes(int arr[], int n){
        int count=0;
        int maxCount=0;
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                count++;
            }else{
                count=0;
            }
            maxCount=Math.max(count,maxCount);
        }
        return maxCount;
    }
    public static String twoSum(int arr[], int n, int target){
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(target-arr[i])){
                return "true";
            }
            map.put(arr[i], i);
        }
        return "No";
    }
    public static int [] arrange(int arr[],int n){
        int cnt0=0, cnt1=0,cnt2=0;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                cnt0++;
            }else if(arr[i]==1){
                cnt1++;
            }else{
                cnt2++;
            }
        }
        for(int i=0;i<cnt0;i++){
            arr[i]=0;
        }
        for(int i=cnt0;i<cnt0+cnt1;i++){
            arr[i]=1;
        }
        for(int i=cnt0+cnt1;i<n;i++){
            arr[i]=2;
        }
        return arr;
    }
    public static int majorityEle(int arr[], int n){
        int cnt=0, ele=0;
        for(int i=0;i<n;i++){
            if(cnt==0){
                ele=arr[i];
                cnt=1;
            }else if(ele==arr[i]){
                cnt++;
            }else{
                cnt--;
            }
        }
        int cnt1=0;
        for( int i=0;i<n;i++){
            if(arr[i]==ele){
                cnt1++;
            }
            if(cnt1>(n/2)){
                return ele;
            }
        }
        return -1;
    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("The majority element is: " + majorityEle(arr, n));
        
        // arrange(arr, n);
        // System.out.println("Array after arranging 0s, 1s and 2s: ");
        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i]+" ");
        // }
        // System.out.println("Enter the target value:");
        // int target = sc.nextInt();
        // System.out.println("Two sum exists: " + twoSum(arr, n, target));
        // System.out.println("No. of consequtive ones are : "+consqutiveOnes(arr, n));
        //  System.out.println("Enter the number of elements in the array2:");
        // int m = sc.nextInt();
        // int arr2[]=new int[m];
        // System.out.println("Enter the elements of the array2:");
        // for(int j=0;j<m;j++){
        //     arr2[j]=sc.nextInt();
        // }
        // ArrayList<Integer> list= union(arr1, arr2, n, m);
        // System.out.println("Union of the two arrays is: ");
        // for(int val:list){
        //     System.out.print(val + " ");
        // }
        // int list[]= intersection(arr1, arr2);
        // System.out.println("Intersection of the two arrays is: ");
        // for(int val:list){
        //     System.out.print(val + " ");
        // }

        // int k=removeDup(arr, n);
        // System.out.println("Array after removing duplicates: ");
        // for(int j=0;j<k;j++){
        // System.out.println(arr[j]+" ");
        // }
        // int largest=LargestEle(arr,n);
        // int secondLargest=secLargestEle(arr,n);
        // System.out.println("The second largest element in the array is: " + secondLargest);
        // System.out.println("The largest element in the array is: " + largest);
        // int res[]= removeZeros(arr, n);
        // System.out.println("Array after removing zeros: ");
        // for(int i=0;i<res.length;i++){
        //     System.out.print(res[i]+" ");
        // }
        // int res[]= rotateArr(arr, n);
        // System.out.println("Array after rotation: ");
        // for(int i=0;i<res.length;i++){
        //     System.out.print(res[i]+" ");
        // }
        // System.out.println("enter the value of k:");
        // int k=sc.nextInt();
        // rotatByK(arr, k);
        // System.out.println("Array after rotating by k: ");
        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i]+" ");
        // }
    }
}