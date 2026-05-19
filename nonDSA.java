import java.util.*;
public class nonDSA{
    public static void swap(int a , int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println("after swap a= "+a+", b = "+b);
        //wo temp
        //a=a+b; b= a-b;a=a-b;
    }
    public static void bubbleSort(int arr[]){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void printArr(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;++i){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void palindrome(int a){
        int temp=a;
        int sum=0;
        while(a>0){
            int rem=a%10;
            sum+=sum*10+rem;
            a=a/10;
        }
        if(sum==temp){
            System.out.println(a+" is a palindrome");
        }else{
            System.out.println(a+" is not a palindrome");
        }
    }
    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        return n*factorial(n-1);
    }
    public static int fibonacci(int n){
        int f[]=new int[n+2];
        f[0]=0;
        f[1]=1;
        for(int i=2;i<=n;i++){
            f[i]=f[i-1]+f[i-2];
        }
        return f[n];
    }
    public static String revStr(String s){
        char ch;
        String rev=" ";
        for(int i=0;i<s.length();i++){
            ch=s.charAt(i);
            rev=ch+rev;
        }
        return rev;
    }
    public static int remDupArr(int arr[],int n){
        if(n==0 || n==1){
            return n;
        }
        int j=0;
        for(int i=0;i<n-1;i++){
            if(arr[i]!=arr[i+1]){
                arr[j++]=arr[i];
            }
        }
        arr[j++]=arr[n-1];
        return j;
    }
    public static int secLargest(int arr[]){
        int largest=arr[0];
        int secLarge=-1;
        for(int i=0; i< arr.length;i++){
            if(arr[i]>largest){
                secLarge=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest && arr[i]>secLarge){
                secLarge=arr[i];
            }
        }
        return secLarge;
    }
    public static int gcd(int a, int b ){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
    static int lcm(int a, int b, int gcdVal){
        return Math.abs((a*b)/gcdVal);
    }
    public static int sumOfDigits(int a){
        int sum=0;
        while(a!=0){
            sum=sum+a%10;
            a=a/10;
        
        }
        return sum; 
    }
    public static void VowCons(String s){
        int n=s.length();
        int vowels=0;
        int consonents=0;
        s=s.toLowerCase();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                vowels++;
            }else if(ch>='a' && ch<='z'){
                consonents++;
            }
        }
        System.out.println(" no of vowels = "+vowels+" no of consonents = "+consonents);
    }
    public static void Armstrong(int n){
        int sum=0;
        int temp=n;
        while(n!=0){
            int rem=n%10;
            sum=(int) (sum+Math.pow(rem,3));
            n=n/10;
        }
        if(sum==temp){
            System.out.println("armstrong no.");
        }else{
            System.out.println("not armstrong no.");
        }
    }
    public static boolean isPrime(int n){
        if(n<0){
            return false;
        }
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static int getMin(int arr[]){
        int n=arr.length;
        int res=arr[0];
        for(int i=0;i<n;i++){
            // comparing with index 0
            res=Math.min(res, arr[i]);
        }
        return res;
    }
    public static int getMax(int arr[]){
        int n=arr.length;
        int res=arr[0];
        for(int i=0;i<n;i++){
            // comparing with index 0
            res=Math.max(res, arr[i]);
        }
        return res;
    }
    public static int binarySearch(int arr[], int low, int high, int key){
        while(low<high){
            int mid=low+(high-low)/2;
            if(arr[mid]==key){
                return mid;
            }
            if(arr[mid]<key){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }
    public static void mergeSortedArrays(int arr1[],int arr2[],int arr3[], int n1, int n2){
        int i=0,j=0,k=0;
        while(i<n1 && j<n2){
            if(arr1[i]<arr2[j]){
                arr3[k++]=arr1[i++];
            }else{
                arr3[k++]=arr2[j++];
            }
        }
        while(i<n1){
            arr3[k++]=arr1[i++];
        }
        while(j<n2){
            arr3[k++]=arr2[j++];
        }
    }
    public static int[] twoSum(int arr[], int target){
        int n=arr.length;
        int []ans=new int[2];
        ans[0]=ans[1]=-1;
        HashMap<Integer, Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            int num=arr[i];
            int moreNeeded=target-num;
            if(map.containsKey(moreNeeded)){
                ans[0]=map.get(moreNeeded);
                ans[1]=i;
                return ans;
            }
            map.put(arr[i],i);
        }
        return ans;
    }

    
    public static void main(String args[]){
        //swap
        Scanner sc=new Scanner(System.in);
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // System.out.println("before swaping a = "+a+", b= "+b);
        // swap(a,b);

        //bubble sort
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        // System.out.println("enter elements into array ");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // bubbleSort(arr);
        // System.out.println("after sorting: ");
        // printArr(arr);

        //palindrome
        // System.out.println("enter a no.");
        // int a=sc.nextInt();
        // palindrome(a);

        //factorial
        // int n=sc.nextInt();
        // System.out.println(factorial(n));

        //fibonacci
        // int n=sc.nextInt();
        // for(int i=0;i<=n;i++){
        //     System.out.print(fibonacci(i)+" ");
        // }

        //reverse string
        //String s=sc.nextLine();
        // StringBuilder s1=new StringBuilder();
        // s1.append(s);
        // System.out.println(s1.reverse());
        // System.out.print(revStr( s));

        //remove duplicates
        // int n=sc.nextInt();
        // int arr[]=new int[n+1];
        // System.out.print("Enter elements into array: ");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // n=remDupArr(arr, n);
        // for(int i=0;i<n;i++){
        //     System.out.println(arr[i]+" ");
        // }

        //seclargest
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        // System.out.println("enter array elements");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // System.out.println(secLargest(arr));

        //gcd and lcm
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // int gcdVal=gcd(a, b);
        // System.out.println("gcd is= "+gcd(a, b));
        // System.out.println("lcm is = "+lcm( a, b, gcdVal));

        //sum of digits
        // int a = sc. nextInt();
        // System.out.println("sum of digits= "+ sumOfDigits( a));

        //no. of vowels and consonents
        // String s= sc.nextLine();
        // VowCons(s);

        //armstrong no.
        // System.out.println("enter any numbber");
        // int n=sc.nextInt();
        // Armstrong(n);

        //prime no.
        // System.out.println("enter any no.");
        // int n=sc.nextInt();
        // System.out.println(isPrime( n));

        // //min max in array
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        // System.out.println("enter elements in array");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // System.out.println("min element is = "+getMin(arr));
        // System.out.println("min element is = "+getMax(arr));

        //binary search
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        // System.out.println("enter no. to search= ");
        // int key=sc.nextInt();
        // System.out.println("enter elements in array");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // int res= binarySearch(arr, 0,  n-1, key);
        // if(res==-1){
        //     System.out.println("not found");
        // }else{
        //     System.out.println("found at= "+res+1);
        // }

        //merging 2 sorted arrays
        // System.out.println("enter the array size of arr1");
        // int n1=sc.nextInt();
        // int arr1[]=new int[n1];
        // System.out.println("enter the array elements of arr1");
        // for(int i=0;i<n1;i++){
        //     arr1[i]=sc.nextInt();
        // }
        // System.out.println("enter the array size of arr2");
        // int n2=sc.nextInt();
        // int arr2[]=new int[n2];
        // System.out.println("enter the array elements of arr2");
        // for(int i=0;i<n2;i++){
        //     arr2[i]=sc.nextInt();
        // }
        // int arr3[]=new int[n1+n2];
        // mergeSortedArrays(arr1, arr2, arr3, n1, n2);
        // for(int i=0;i<arr3.length;i++){
        //     System.out.print(arr3[i]+" ");
        //}  
        int n=sc.nextInt(); 
        int arr[]=new int[n]; 
        System.out.println("enter elements in array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        twoSum(arr, target);
       
    }
}