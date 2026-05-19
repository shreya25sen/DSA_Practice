import java.util.*;
class TCS{
    public static int seclargest(int arr[], int n){
        int largest=Integer.MIN_VALUE;
        int sLargest=Integer.MIN_VALUE;
        if(n<2){
            return -1;
        }
        for(int i=0;i<n;i++){
            if(arr[i]>largest){
                sLargest=largest;
                largest=arr[i];
            }
            else if(arr[i]!=largest && arr[i]>sLargest){
                sLargest=arr[i];
            }
        }
        return sLargest;
    }
    public static void printArr(int arr[], int n){
        System.out.println("the reversed array is: ");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
    }
    static void reverse(int arr[], int start, int end){
        if(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            reverse(arr, start+1, end-1);
        }
    }
    static void freq(int arr[], int n){
        Map<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i], map.get(arr[i])+1);
            }else{
                map.put(arr[i], 1);
            }
        }
        for(Map.Entry<Integer,Integer>entry : map.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
    }
    static boolean palindrome(int i, String s){
        if(i>=s.length()/2){
            return true;
        }
        if(s.charAt(i)!=s.charAt(s.length()-i-1)){
            return false;
        }
        return palindrome(i+1, s);
    }    
    public static void vowCons(String s){
        int vowels=0, consonents=0, whitespace=0;
        String str=s.toLowerCase();
        for(int i=0; i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                vowels++;
            }else if(ch>='a' || ch<='z'){
                consonents++;
            }else if(ch==' '){
                whitespace++;
            }
        }
        System.out.println("vowels are : "+vowels);
        System.out.println("consonents are : "+consonents);
        System.out.println("whitespaces are : "+whitespace);
    }
    public static int[]  moveZero(int arr[], int n){
        int i=0;
        for(int j=0;j<n;j++){
            if(arr[j]!=0){
                arr[i]=arr[j];
                i++;
            }}
            for(int k=i;k<n;k++){
                arr[k]=0;
            }
        
        return arr;
    }
    public static int calcSunday(String arr[],String s, int n){
        int i=0;
        while(i<arr.length && !arr[i].equals(s)){
            i++;
        }          
        int remDays=6-i;
        n=n-remDays;
        int result=1;
        if(n>0){
            result+=n/7;
        }
        return result;
    }
    public static int removeDup(int arr[], int n){
        int i=0;
        for(int j=1;j<n;j++){
            if(arr[i]!=arr[j]){
                i++;
                arr[i]=arr[j];
            }
        }
        return i+1;
    }
    public static void dutchFlag(int arr[], int n){
        int cnt0=0,cnt1=0,cnt2=0;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                cnt0++;
            }else if(arr[i]==1){
                cnt1++;
            }else if(arr[i]==2){
                cnt2++;
            }}
            int j=0;
            while(cnt0>0){
                arr[j++]=0;
                cnt0--;
            }while(cnt1>0){
                arr[j++]=1;
                cnt1--;
            }while(cnt2>0){
                arr[j++]=2;
                cnt2--;
            
        }
    }
    public static int mulNum(int num){
        int res=1;
        while(num>1){
            int rem=num%10;
            res=res*rem;
            num=num/10;
        }
        return res;
    }
    public static String rem_Vowels(String s){
        return s.replaceAll("[aeiouAEIOU]", "");
    }
    public static String revStr(String s){
        StringBuilder str=new StringBuilder(s);
        str.reverse();
        String str1=str.toString();
        return str1;
    }
    public static int numbString(String s){
        String temp="0";
        int sum=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                temp+=ch;
            }else{
                sum+=Integer.parseInt(temp);
                temp="0";
            }
        }
        return sum+Integer.parseInt(temp);
    }
    public static int subArraySum(int arr[], int k){
        int sum=0;
        int count=0;
        Map<Integer, Integer>map=new HashMap<>();
        map.put(0,1);
        for(int num:arr){
            sum+=num;
            int diff=sum-k;
            if(map.containsKey(diff)){
                count+=map.get(diff);
            }
            if(map.containsKey(sum)){
                map.put(sum,map.get(sum)+1);
            }else{
                map.put(sum,1);
            }
        }
        return count;

    }
    public static void characterFreq(String str){
        int freq[]=new int[26];
        for(char ch:str.toCharArray()){
            if(Character.isLowerCase(ch)){
                freq[ch-'a']++;
            }
        }
        StringBuilder res=new StringBuilder();
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                res.append ((char)(i+'a')).append(":").append(freq[i]).append(" ");
            }
        }
        System.out.println(res.toString().trim());
    }
    public static int largest(int n, int arr[]){
        int max=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public static void removeDup(int arr[]){
        Set s=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            s.add(arr[i]);
        }
        System.out.println(s);
        

    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        // System.out.println("enter elements in array: ");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // // System.out.println(seclargest(arr, n));
        // // reverse(arr, 0, n-1);
        // // printArr(arr, n);
        // freq(arr, n);
        // System.out.println("enter string");
        // String s=sc.nextLine();
        // System.out.println(palindrome(0, s));
        // vowCons( s);
        // int sum=IntStream.of(arr).sum();
        // System.out.println(sum);
        // int ans[]=moveZero(arr, n);
        // for(int i=0;i<n;i++){
        //     System.out.print(ans[i]+" ");
        // }
        // System.out.println();
        // String arr[]={"mon","tues","wed","thurs","fri","sat","sun"};
        // System.out.println("enter the start day");
        // String s=sc.nextLine();
        // System.out.println("enter the no. of days");
        // int n=sc.nextInt();
        // System.out.println(calcSunday(arr,s,n));
        // int sum=IntStream.of(arr).sum();
        // int avg=sum/n;
        // System.out.println(avg);
        // int k=removeDup(arr, n);
        // for(int i=0;i<k;i++){
        //     System.out.print(arr[i]+" ");
        // }
        // dutchFlag(arr, n);
        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i]+" ");
        // }
        // System.out.println("enter a number");
        // int num=sc.nextInt();
        // System.out.println(mulNum(num));
        // System.out.println("enter a string");
        // String s=sc.nextLine();
        //System.out.println(rem_Vowels( s));
        //System.out.println(revStr(s));
        // System.out.println(numbString( s));
        //System.out.println(sumStr(s));
        // System.out.println("enter the sum");
        // int k=sc.nextInt();
        // System.out.println(subArraySum(arr,  k));
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //System.out.println(largest(n, arr));
       removeDup(arr);
       for(int i=0;i<n;i++){
        System.out.println(arr[i]+" ");
       }
    }
}

        

    
