import java.util.*;
public class RecursionBasics{
    public static void PrintDec(int n){
        if(n==1){
            System.out.println(n);
            return;
        }
        System.out.print(n+" ");
        PrintDec(n-1);
    }
    public static void PrintInc(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        PrintInc(n-1);  
        System.out.print(n+" ");      
    }
    public static int Fact(int n){
        if(n==0){
            return 1;
        }
        int f= Fact(n-1);
        int fn=n*Fact(n-1);
        return fn;
    }
    public static int SumOfNat(int n){
        if(n==0){
            return 0;
        }
        int f=SumOfNat(n-1);
        int fn=n+SumOfNat(n-1);
        return fn;
    }
    public static int Fibo(int n){
        if(n==0 || n==1){
            return n;     
        }
        int f1=Fibo(n-1);
        int f2=Fibo(n-2);
        int fin=f1+f2;
        return fin;
    }
    public static boolean isSorted(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr,i+1);
    }
    public static int firstOcc(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return firstOcc(arr,key,i+1);
    }
    public static int lastOcc(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        int isFound=lastOcc(arr,key,i+1);
        if(isFound==-1 && arr[i]==key){
            return i;
        }
        return isFound;
    }
    public static int power(int x,int n){
        if(n==0){
            return 1;
        }
        return x*power(x,n-1);
    }
    public static int optPower(int x,int n){
        if(n==0){
            return 1;
        }
        int halfPow=optPower(x,n/2)*optPower(x,n/2);
        if(n%2!=0){
            halfPow=x*halfPow;
        }
        return halfPow;
    }
    public static int TilingProb(int n){
        if(n==0 || n==1){
            return 1;
        }
        int fnm1=TilingProb(n-1); //vertical
        int fnm2=TilingProb(n-2); //horizontal
        int TotWays=fnm1+fnm2;
        return TotWays;
    }
    public static void rem_dup(String str, int indx,StringBuilder newStr,boolean map[]){
        if(indx==str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar=str.charAt(indx);
        if(map[currChar-'a']==true){
            rem_dup(str,indx+1,newStr,map);
        }else{
            map[currChar-'a']=true;
            rem_dup(str,indx+1,newStr.append(currChar),map);
        }
    }
    public static void main(String args[]){
        // int n=15;
        // Fact(n);
        // System.out.println(SumOfNat(n));
        // System.out.print(Fibo(1));
        // System.out.print(Fibo(2));
        // System.out.print(Fibo(3));
        // System.out.print(Fibo(4));
        // System.out.print(Fibo(5));
        int arr[]={5,0,9,9,7,5,4,4,5};
        //System.out.println(isSorted(arr,0));
        //System.out.println(firstOcc(arr,5,0));
        System.out.println(lastOcc(arr,5,0));
        System.out.println(power(2,10));
        System.out.println(optPower(5,2));
        System.out.println(TilingProb(3));
        String str="appnnacollege";
        rem_dup(str,0,new StringBuilder(""),new boolean[26]);


    }
}

    




