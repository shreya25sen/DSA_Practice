import java.util.*;
import java.util.Arrays;
public class Practice{
    public static void rev(int arr[]){
        int start=0, end=arr.length-1;
        while(start<end){
            int temp=arr[end];
            arr[end]=arr[start];
            arr[start]=temp;
            start++;
            end--;
        }
    }
    public static void pair(int arr[]) {
        int tp = 0;
        for (int i = 0; i < arr.length; i++) {
            int curr = arr[i];
            for (int j = i+ 1; j < arr.length; j++) {
                System.out.print(curr + " , " + arr[j] + "    ");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total pairs = " + tp);
    }
    public static void subArr(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            //int start=i;
            for(int j=i;j<arr.length-1;j++){
                //int end=j;
                for(int k=i;k<=j;k++){
                    System.out.print(" "+arr[k]+" ");
                }
                System.out.println();
            }
        }
    }
    public static int trapRain(int bar[]){
        //left max 
        int leftMax[]=new int[bar.length];
        int rightMax[]=new int[bar.length];
        leftMax[0]=bar[0];
        int trappedWater=0;
        rightMax[bar.length-1]=bar[bar.length-1];
        for(int i=1;i<bar.length;i++){
            leftMax[i]= Math.max(bar[i],leftMax[i-1]);
        }
        for(int i=bar.length-2;i>=0;i--){
            rightMax[i]=Math.max(bar[i],rightMax[i+1]);
        }
        for(int i=0;i<bar.length;i++){
            int waterlevel=Math.min(leftMax[i],rightMax[i]);
            trappedWater+=waterlevel-bar[i];
        }
        return trappedWater;

    }

    public static int  Stock(int price[]){
        int maxProfit=0;
        int bp=Integer.MAX_VALUE;
        for(int i=0;i<price.length-1;i++){
            if(bp<price[i]){
                int profit=price[i]-bp;
                maxProfit=Math.max(profit,maxProfit);
            }
            else{
                bp=price[i];
            }
        }
        return maxProfit;

    }

    public static int largest(int num[]){
        int max=num[0];
        for(int i=0;i<num.length-1;i++){
            if(max<num[i]){
                max=num[i];
            }
        }
        return max;
    }
    public static int secLargest(int num[]){
        int largest=num[0];
        int sLarge=-1;
        for(int i=0;i<num.length;i++){
            if(num[i]>largest){
                sLarge=largest;
                largest=num[i];
            }
            else if(num[i]>sLarge && num[i]<largest){
                sLarge=num[i];
            }
        }
        return sLarge;
    }

    public static int removeDup(int dup[], int n){
        if(n==0 || n==1){
            return n;
        }
        int j=0;
        for(int i=0;i<n-1;i++){
            if(dup[i]!= dup[i+1]){
                dup[j++]=dup[i];
            }
        }
        dup[j++]=dup[n-1];
        return j;
    }
    public static boolean findKey(int mat[][],int key){
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==key){
                    System.out.println("Key found at = "+i+","+j);
                    return true;
                }
            }
        }
        System.out.println("not found");
        return false;
    }
    public static void spiralMat(int matrix[][]){
        int startRow=0;
        int startCol=0;
        int endRow=matrix.length-1;
        int endCol=matrix[0].length-1;
        while(startRow<=endRow && startCol<=endCol){
            //top 
            for(int j=startCol;j<=endCol;j++){
                System.out.print(matrix[startRow][j]+"   ");
            }
            //right
            for(int i=startRow+1;i<=endRow;i++){
                System.out.print(matrix[i][endCol]+"   ");
            }
            //bottom
            for(int j=endCol-1;j>=startCol;j--){
                if(startRow==endRow){
                    break;
                }
                System.out.print(matrix[endRow][j]+"  ");
            }
            //left
            for(int i=endRow-1;i>=startRow+1;i--){
                if(startCol==endCol){
                    break;
                }
                System.out.print(matrix[i][startCol]+"  ");
            }
            startCol++;
            startRow++;
            endCol--;
            endRow--;
            System.out.println();
        }
    }
    public static int diaSum(int matrix[][]){
        int sum=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix.length;j++){
                if(i==j){
                    sum+=matrix[i][j];
                }else if(i+j==matrix.length-1){
                    sum+=matrix[i][j];
                }
            }
        }
        return sum;
    }
    public static boolean isSorted(int arr[],int i){
        if(i== arr.length-1){
            return true;
        }if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }
    public static int firstOccurance(int fo[], int key, int i){
        if(i==fo.length-1){
            return -1;
        }if(fo[i]==key){
            return i;
        }
        return firstOccurance(fo, key, i+1);
    }
    public static int lastOccurance(int fo[], int key, int i){
        if(i==fo.length-1){
            return -1;
        }
        int found=lastOccurance(fo, key, i+1);
        if(found==-1 && fo[i]==key){
            return i;
        }
        return found;
    }
    public static int optPow(int a, int b){
        if(b==0){
            return 1;
        }
        int halfPow=optPow(a, b/2)*optPow(a, b/2);
        if(b%2!=0){ // odd power
           halfPow=a*halfPow;
        }else{
            halfPow=optPow(a, b/2)*optPow(a, b/2);
        }
        return halfPow;
    
    }
    // public void rotate(int arr[], int k){
    //     k%=arr.length;
    //     int n=arr.length;
    //     revNum(arr, 0, n-1);
    //     revNum(arr, 0, k-1);
    //     revNum(arr, k, n-1);
    // }
    // public void revNum(int arr[], int start, int end){
    //     if(start<end){
    //         int temp= arr[start];
    //         arr[start]=arr[end];
    //         arr[end]=temp;
    //         start++;
    //         end--;
    //     }
    // }
    public static void Rotatetoright(int[] arr, int n, int k) {
        if (n == 0)
          return;
        k = k % n;
        if (k > n)
          return;
        int[] temp = new int[k];
        for (int i = n - k; i < n; i++) {
          temp[i - n + k] = arr[i];
        }
        for (int i = n - k - 1; i >= 0; i--) {
          arr[i + k] = arr[i];
        }
        for (int i = 0; i < k; i++) {
          arr[i] = temp[i];
        }
      }
    
      public static void printDuplicates(String s){
        int len=s.length();
        char[] chars=s.toCharArray();
        Arrays.sort(chars);
        String sortedStr=new String(chars);
        for(int i=0;i<len;i++){
            int count=1;
            while((i<len-1) && sortedStr.charAt(i)==sortedStr.charAt(i+1)){
                count++;
                i++;
            }
            if(count>1){
                System.out.println(sortedStr.charAt(i)+ "  count=  "+count);
            }
        }
    }

    public static String longestPrefix(String strs[]){
        StringBuilder ans=new StringBuilder();
        Arrays.sort(strs);
        String first=strs[0];
        String last=strs[strs.length-1];
        for(int i=0;i<Math.min(first.length(), last.length());i++){
            if(first.charAt(i)!=last.charAt(i)){
                return ans.toString();
            }
            ans.append(first.charAt(i));
        }
        return ans.toString();
    }
    public static void main(String args[]){
        // int arr[]={1,2,3,4,5};
        // // rev(arr);
        // // for(int i=0;i<arr.length;i++){
        // //     System.out.print(arr[i]+" ");
        // // }
        // // System.out.println();
        // pair(arr);
        // subArr(arr);

        // int bar[]={4,2,0,6,3,2,5};
        // System.out.println("trapped water= "+trapRain( bar));

        // int price[]={7,1,5,3,6,4};
        // System.out.println(Stock(price));

        // int num[]={2,5,1,3,0};
        // System.out.println("largest no is = "+largest(num));
        // System.out.println("Second largest ele= "+secLargest( num));

        // int dup[]={0,0,1,1,1,2,2,2,3,3,4};
        // int n=dup.length;
        
        // n=removeDup(dup, n);
        // for(int i=0;i<n;i++){
        //     System.out.print(dup[i]+" ");

        // }
        // int mat[][]={{1,2},{3,4},{5,6},{7,8}};
        // int key=4;
        // findKey( mat, key);

        // int matrix[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        // spiralMat(matrix);
        // System.out.println("sum of mat is = "+diaSum( matrix));

        // System.out.println(isSorted(arr, 0));

        // int fo[]={8,3,6,9,5,10,2,5,3};
        // System.out.println(firstOccurance(fo,  5, 0));
        // System.out.println(lastOccurance(fo,  5, 0));

        // int a=2, b=5;
        // System.out.println(optPow(a, b));

        Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        // System.out.println("enter the rotate value");
        // int k=sc.nextInt();
        // System.out.println("enter elements in array");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // } 
        // Practice p=new Practice();
        // p.rotate(arr, k);

        // System.out.println("Array after rotation:");
        // for (int i=0; i<n;i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // int n=sc.nextInt();
        // int arr[]=new int[n];
        // System.out.println("enter rotating index");
        // int k=sc.nextInt();
        // System.out.println("enter elements into array");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }
        // Rotatetoright(arr, n, k);
        // System.out.println("After Rotating the elements to right ");
        // for (int i = 0; i < n; i++) {
        //   System.out.print(arr[i] + " ");
        // }
        // System.out.println("enter string ");
        // String s=sc.nextLine();
        // printDuplicates(s);
        String [] strs=new String[3];
        System.out.println("enter strings in array");
        for(int i=0;i<strs.length;i++){
            strs[i]=sc.nextLine();
        }
        System.out.println(longestPrefix(strs));
    }
}