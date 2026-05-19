import java.util.*;
import java.util.Arrays;

public class pwc{
    public static String countNos(int a, int b){
        int result=1;
        int power=0;
        for(int i=a; i<=b; i++){
            result=result*i;
        }
        while(result%10==0){
            power=power+1;
            result=result/10;
        }
        return result +" *10 ^"+ power;
    }
    public static int[] moveZeros(int [] chocolates){
        int i=0;
        for(int j=0;j<chocolates.length;j++){
            if(chocolates[j]!=0){
                chocolates[i]=chocolates[j];
                i++;
            }
        }
        for(int k=i;k<chocolates.length;k++){
            chocolates[k]=0;
        }
        return chocolates ;
    }

    public static void freqChar(String str){
        int freq[]=new int[26];
        for(char ch:str.toCharArray()){
            if(Character.isLowerCase(ch)){
                freq[ch-'a']++;
            }
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                res.append((char)(i+'a')).append(":").append(freq[i]).append(" ");
            }
        }
        System.out.println(res.toString().trim());
    }

    public static void reverseArr(int arr[]){
        int right=0, left=arr.length-1;
        while(left<right){
            int temp=arr[right];
            arr[right]=arr[left];
            arr[left]=temp;
            left++;
            right--;
        }
    }
    public static void removeDup(int arr[]){
        HashSet<Integer> s=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            s.add(arr[i]);
        }
        System.out.println(s);
    }
    public static List<Integer> findDup(int arr[]){
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    if(!res.contains(arr[j])){
                        res.add(arr[j]);
                    }
                }
            }
        }
        return res;
    }
    public static void reverse(int arr[], int start, int end){
        int temp;
        while(start<end){
            temp=arr[end];
            arr[end]=arr[start];
            arr[start]=temp;
            start++;
            end--;
        }
    }
    public static HashSet<Integer> unique(int arr[]){
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        return set;
    }
    public static String duplicate(String s){
        HashSet<Character> ch=new HashSet<>();
        StringBuilder res=new StringBuilder();
        for(char c: s.toCharArray()){
            if(!ch.contains(c)){
                ch.add(c);
                res.append(c);
            }
        }
        return res.toString();
    }
    public static String numtochar(String s){
        StringBuilder com=new StringBuilder();
        for(int i=0;i< s.length()-1 ;i+=2){
            char ch=s.charAt(i);
            int count=Character.getNumericValue(s.charAt(i+1));
            while(count>0){
                com.append(ch);
                count--;
            }
        }
        return com.toString();
    }
    public static String chartonum(String s){
        StringBuilder res=new StringBuilder();
        int count=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
            }else{
                res.append(s.charAt(i-1)).append(count);
            }
        }
        return res.toString();
    }
    public static int[] moveZero(int arr[]){
        int i=0;
        for(int j=0;j<arr.length;j++){
            if(arr[j]!=0){
                arr[i]=arr[j];
                i++;
            }
        }
        for(int k=i;k<arr.length;k++){
            arr[k]=0;
        }
        return arr;
    }
    public static int[] twosum(int arr[], int target){
        int ans[]=new int[2];
        ans[0]=ans[1]=-1;
        HashMap<Integer, Integer> mpp=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            int moreNeed=target-num;
            if(mpp.containsKey(moreNeed)){
                ans[0]=mpp.get(moreNeed);
                ans[1]=i;
                return ans;
            }
            mpp.put(arr[i],i);
        }
        return ans;

    }
   static List<Integer> findUnion(int[] arr1, int[] arr2) {
        List<Integer> union = new ArrayList<>();
        int i = 0, j = 0, n = arr1.length, m = arr2.length;
        
        while (i < n && j < m) {
            if (arr1[i] < arr2[j]) {
                union.add(arr1[i++]);
            } else if (arr1[i] > arr2[j]) {
                union.add(arr2[j++]);
            } else { 
                union.add(arr1[i++]); 
                j++; 
            }
            while (i > 0 && i < n && arr1[i] == arr1[i - 1]) i++; // Skip duplicates in arr1
            while (j > 0 && j < m && arr2[j] == arr2[j - 1]) j++; // Skip duplicates in arr2
        }
        
        while (i < n) {
            if (union.isEmpty() || union.get(union.size() - 1) != arr1[i]) 
                union.add(arr1[i]);
            i++;
        }
        
        while (j < m) {
            if (union.isEmpty() || union.get(union.size() - 1) != arr2[j]) 
                union.add(arr2[j]);
            j++;
        }
        
        return union;
    }
  
    public static void main(String args[]){
        // int a=1;
        // int b=5;
        // System.out.println(countNos(a,  b));   
        // int [] chocolates={4,5,0,1,9,0,5,0};   
        // int result[]= moveZeros(chocolates);
        // for(int i=0;i<result.length;i++){
        //     System.out.print( result[i]+" ");
        // }
        // System.out.println();
        Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        // // sc.nextLine();
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // // removeDup(arr);
        // // sc.close();
        // // for(int i=0;i<n;i++){
        // //     System.out.print(arr[i]+"  ");
        // // }
        // HashSet<Integer> a=unique(arr);
        // for(int i:a){
        //     System.out.println(i+" ");
        // }
        //String s="aaabbbbccccdd";
        //System.out.println(numtochar(s));
        //System.out.println(chartonum(s));
        
        // String s="abcabcbb";
        // StringBuilder seq=new StringBuilder();
        // Set<Character> set=new HashSet<>();
        // for(int i=0;i<s.length();i++){
        //     set.add(s.charAt(i));
            // if(!set.contains(s.charAt(i))){
            //     set.add(s.charAt(i));
            // }
        
        // int arr[]={1,0,8,0,2,3,4,0,0,2,0};
        // int res[]=moveZero(arr);
        // for(int i=0;i<res.length;i++){
        //     System.out.print(arr[i]+" ");
        // }
        // int arr[]={2,6,5,8,11};
        // int target=14;
        // int res[]=twosum(arr, target);
        // for(int i=0;i<res.length;i++){
        //     System.out.print(res[i]+" ");
        // }
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
        
        List<Integer> union = findUnion(arr1, arr2);
        System.out.println("Union of arr1 and arr2 is: " + union);
        System.out.println(" ")

        
        
    }
}