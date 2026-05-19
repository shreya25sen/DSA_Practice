import java.util.*;
import java.util.Arrays;
public class DynamicProg{
    //climbing stairs(recursive)
    public static int countWays(int n,int ways[]){
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        if(ways[n]!=-1){
            return ways[n];
        }
        ways[n]= countWays(n-1,ways)+countWays(n-2,ways);
        return ways[n];
    }

    public static int fibonacci(int n, int f[]){
        //memoization
        if(n==0 || n==1){
            return n;
        }
        if(f[n]!=0){   // if not 0 then the fibonacci is already calculated and stored
            return f[n];
        }
        f[n]= fibonacci(n-1,f)+fibonacci(n-2,f);
        return f[n];

    }

    public static int fibTabu(int n){
        //tabulation
        int dp[]=new int[n+1];
        dp[0]=0;
        dp[1]=1;
        for(int i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    public static int countWaysTabu(int n){
        int dp[]= new int[n+1];
        dp[0]=1;
        //tabulation loop
        for(int i=1;i<=n;i++){
            if(i==1){ //as i-2 will become negative
                dp[i]=dp[i-1]+0;
            }else{
                dp[i]=dp[i-1]+dp[i-2];
            }
        }
        return dp[n];
    }

    public static int knapsack(int val[],int wt[],int w, int n, int dp[][]){ //n to identify the item
        if(w==0 || n==0){
            return 0;
        }
        if(dp[n][w]!=-1){
            return dp[n][w];
        }
        // n = total no. of items and we are travelling back to front
        if(wt[n-1]<=w){
            //include
            //int ans1=val[n-1]+knapsack(val,wt,w-wt[n-1],n-1);
            int ans1=val[n-1]+knapsack(val,wt,w-wt[n-1],n-1,dp);

            //exclude
            //int ans2=knapsack(val, wt, w, n-1);
            int ans2=knapsack(val,wt,w,n-1,dp);

            //return Math.max(ans1,ans2);
            dp[n][w]=Math.max(ans1,ans2);
            return dp[n][w];
        }else{// not valid
            //return knapsack(val, wt, w, n-1);
            //return knapsack(val, wt, w, n-1,dp);
            dp[n][w]=knapsack(val, wt, w, n-1,dp);
            return  dp[n][w];
        }
    }

    //knapsacktabu print
    public static void print(int dp[][]){
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public static int knapsackTab(int val[],int wt[],int w){
        int n=val.length;
        int dp[][]=new int[n+1][w+1];
        for(int i=0;i<dp.length;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<dp[0].length;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<w+1;j++){
                int v=val[i-1]; //ith item value
                int W=wt[i-1];//ith item weight
                if(W<=j){
                    int incProfit=v+dp[i-1][j-W];
                    int excProfit=dp[i-1][j-W];
                    dp[i][j]=Math.max(incProfit,excProfit);
                }else{
                    int excProfit=dp[i-1][j];
                    dp[i][j]=excProfit;
                }
            }
        }
        print(dp);
        return dp[n][w];

    }


    public static boolean targetSumSubset(int arr[],int sum){
        int n=arr.length;
        boolean dp[][]=new boolean[n+1][sum+1];
        //i- items j=target sum
        for(int i=0;i<n+1;i++){
            dp[i][0]=true;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                int v=arr[i-1];
                //include
                if(v<=j && dp[i-1][j-v]==true){
                    dp[i][j]=true;
                }
                //exclude
                else if(dp[i-1][j]==true){
                    dp[i][j]=true;
                }
            }
        }
        printTS(dp);
        return dp[n][sum];
    }
    public static void printTS(boolean dp[][]){
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    //unbounded knapsack
    public static int unboundedKnapsack(int val1[],int wt1[],int w1){
        int n=val1.length;
        int dp[][]=new int[n+1][w1+1];
        for(int i=0;i<n+1;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<w1+1;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<w1+1;j++){
                if(wt1[i-1]<=j){
                    dp[i][j]=Math.max(val1[i-1]+dp[i][j-wt1[i-1]],dp[i-1][j]);
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][w1];
    }

    public static int coinChange(int coins[],int sum2){
        int n=coins.length;
        int dp[][]=new int [n+1][sum2+1];
        //i-- coins    j--coins
        //when sum=0
        for(int i=0;i<n+1;i++){
            dp[i][0]=1;
        }
        for(int j=1;j<sum2+1;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum2+1;j++){
                if(coins[i-1]<=j){
                    dp[i][j]=dp[i][j-coins[i-1]]+dp[i-1][j];
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][sum2];
    }

    public static int rodCutting(int length[],int price[], int totRod){
        //weight=length, val=price, w=total rod (comparing with unbounded knapsack)
        int n=price.length;
        int dp[][]=new int[n+1][totRod+1];

        for(int i=0;i<n+1;i++){
            for(int j=0;j<totRod+1;j++){
                if(i==0 || j==0){
                    dp[i][j]=0;
                }
            }
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<totRod+1;j++){
                //valid
                if(length[i-1]<=j){
                    // dp[i][j]=Math.max(val[i-1]+dp[i][j-wt[i-1]],dp[i-1][j]);
                    dp[i][j]=Math.max(price[i-1]+dp[i][j-length[i-1]],dp[i-1][j]);

                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][totRod];
    }

    public static int lcs(String str1,String str2, int n1, int m){
        if(n1==0 || m==0){
            return 0;
        }
        if(str1.charAt(n1-1)==str2.charAt(m-1)){
            return lcs(str1,str2,n1-1,m-1)+1;
        }else{// difference
            int ans1=lcs(str1,str2,n1-1,m);
            int ans2=lcs(str1,str2,n1,m-1);
            return Math.max(ans1,ans2);
        }

    }
    //memoization
    //dpp, n1
    public static int lcs2(String str1,String str2, int n1, int m, int dpp[][]){
        if(n1==0 || m==0){
            return 0;
        }
        if(dpp[n1][m]!=-1){
            return dpp[n1][m];
        }
        if(str1.charAt(n1-1)==str2.charAt(m-1)){  //last char same
            return dpp[n1][m]=lcs2(str1, str2, n1-1, m-1,dpp)+1;
        }else{  //not same
            int ans1=lcs2(str1, str2, n1-1, m,dpp);
            int ans2=lcs2(str1, str2, n1, m-1,dpp);
            return dpp[n1][m]=Math.max(ans1, ans2);

        }
    }

    public static int lcsTabu(String str1,String str2){
        int n=str1.length();
        int m=str2.length();
        
        int dp[][]=new int[n+1][m+1];
        for(int i=0;i<n+1;i++){
            for(int j=0;j<m+1;j++){
                if(i==0 || j==0){
                    dp[i][j]=0;
                }
            }
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(str1.charAt(i-1)== str2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+1;
                }else{
                    int ans1=dp[i-1][j]; //up cell
                    int ans2=dp[i][j-1]; //left cell
                    dp[i][j]=Math.max(ans1,ans2);
                }
            }
        }
        return dp[n][m];
    }

    public static int longestCommonSubstring(String str11,String str22){
        int n=str11.length();
        int m=str22.length();
        int dp[][]=new int[n+1][m+1];
        int ans=0;

        //initialize (col)
        for(int i=0;i<n+1;i++){
            dp[i][0]=0;
        }
        //row
        for(int j=0;j<m+1;j++){
            dp[0][j]=0;
        }
        //bottom up
        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(str11.charAt(i-1)==str22.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+1;
                    ans=Math.max(ans,dp[i][j]);
                }else{
                    dp[i][j]=0;
                }

            }
        }
        return ans;
    }


    //for longest common subsequence for numbers
    public static int lcs3(int arr1[],int arr2[]){
        int n=arr1.length;
        int m=arr2.length;
        int dp[][]=new int[n+1][m+1];

        for(int i=0;i<n+1;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<m+1;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(arr1[i-1]==arr2[j-1]){
                    dp[i][j]=dp[i-1][j-1]+1;
                }else{
                    int ans1=dp[i-1][j];
                    int ans2=dp[i][j-1];
                    dp[i][j]=Math.max(ans1,ans2);
                }
            }
        }
        return dp[n][m];
    }

    public static int longestCommonSubsequence(int arr1[]){
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        int arr2[]=new int[set.size()]; //sorted unique ele
        int i=0;
        for (int num  : set ) {
            arr2[i]=num;  //storing the ele in new array
            i++;
        }
        Arrays.sort(arr2); //ascending
        return lcs3(arr1,arr2);
    }

    public static int editDist(String word1, String word2){
        int n=word1.length();
        int m=word2.length();
        int dp[][]=new int[n+1][m+1];

        //imitialize
        for(int i=0;i<n+1;i++){
            for(int j=0;j<m+1;j++){
                if(i==0){
                    dp[i][j]=j;
                }
                if(j==0){
                    dp[i][j]=i;
                }
            }
        }
        //bottom up
        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1];
                }else{
                    int add=dp[i][j-1]+1;
                    int del=dp[i-1][j]+1;
                    int rep=dp[i-1][j-1]+1;
                    dp[i][j]=Math.min(add,Math.min(del,rep));
                }
            }
        }
        return dp[n][m];
    }

    //wildcard
    public static boolean isMatch(String s,String p){
        int n=s.length();
        int m=p.length();

        boolean dp[][]=new boolean[n+1][m+1];

        //initialize
        dp[0][0]=true;
        for(int i=1;i<n+1;i++){
            //empty pattern
            dp[i][0]=false;
        }
        //string empty
        for(int j=1;j<m+1;j++){
            if(p.charAt(j-1)=='*'){
                dp[0][j]=dp[0][j-1]; 
            }
        }
        //bottom up
        for(int i=1;i<n+1;i++){
            for(int j=1;j<m+1;j++){
                //case -- if ith char== jth char || jth char==?
                if(s.charAt(i-1)==p.charAt(j-1) || p.charAt(j-1)=='?'){
                    dp[i][j]=dp[i-1][j-1];
                }else if(p.charAt(j-1)=='*'){
                            // matched with last char || matched with empty str
                    dp[i][j]=dp[i-1][j] || dp[i][j-1];
                }else{
                    //"abc" "kgf" not matching at all
                    dp[i][j]=false;
                }
            }
        }
        return dp[n][m];
    }


    //recursion catalan
    public static int catalanRec(int n2){
        if(n2==0 || n2==1){
            return 1;
        }

        int ans=0;
        for(int i=0;i<=n2-1;i++){
            ans+=catalanRec(i)*catalanRec(n2-i-1);
        }
        return ans;
    }

    //memoization
    public static int catalanMem(int n2,int dppp[]){
        if(n2==0 || n2==1){
            return 1;
        }
        if(dppp[n2]!=-1){
            return dppp[n2];
        }
        int ans=0;
        for(int i=0;i<n2;i++){
            ans+=catalanMem(i, dppp)*catalanMem(n2-i-1, dppp);
        }
        return dppp[n2]=ans;
    }

    //tabulation
    public static int catalanTabu(int n2){
        int dp[]=new int[n2+1];
        dp[0]=dp[1]=1;
        for(int i=2;i<n2+1;i++){ //ci
            for(int j=0;j<i;j++){ // ci=cj*ci-j-1
                dp[i]+=dp[j]*dp[i-j-1];
            }
        }
        return dp[n2];
    }

    public static int countBST(int n3){
        int dp[]=new int[n3+1];
        dp[0]=dp[1]=1;
        for(int i=2;i<n3+1;i++){
            for(int j=0;j<i;j++){
                int left=dp[j];
                int right=dp[i-j-1];
                dp[i]+=left*right;
            }
        }
        return dp[n3];
    }

    public static int mountainRanges(int n4){
        int dp[]=new int[n4+1];
        dp[0]=dp[1]=1;
        for(int i=2;i<n4+1;i++){
            //i pairs = mountain ranges=ci
            for(int j=0;j<i;j++){
                    //inside  //outside
                dp[i]+=dp[j]*dp[i-j-1];
            }
        }
        return dp[n4];
    }

    public static int mcm(int arr3[],int i, int j){
        if(i==j){
            return 0; // single matrix case
        }
        int ans=Integer.MAX_VALUE;
        for(int k=i;k<=j-1;k++){
            int cost1=mcm(arr3, i, k); //Ai...Ak=>arr[i-1]Xarr[k]
            int cost2=mcm(arr3, k+1, j); //Ai+1....Aj=>arr[k+1]Xarr[j]
            int cost3=arr3[i-1]*arr3[k]*arr3[j];
            int finalCost=cost1+cost2+cost3;
            ans=Math.min(ans,finalCost);
        }
        return ans; //min cost
    }

    public static int mcmMemo(int arr3[],int i,int j,int ddp[][]){
        if(i==j){
            return 0;
        }
        if(ddp[i][j]!=-1){
            return ddp[i][j];
        }
        int ans=Integer.MAX_VALUE;
        for(int k=i;k<=j-1;k++){
            int cost1=mcmMemo(arr3, i, k,ddp);
            int cost2=mcmMemo(arr3,k+1,j,ddp);
            int cost3=arr3[i-1]*arr3[k]*arr3[j];
            ans=Math.min(ans,cost1+cost2+cost3);
        }
        return ddp[i][j]=ans;
    }

    public static int mcmTabu(int arr3[]){
        int n=arr3.length;
        int dp[][]=new int [n][n];
        for(int i=0;i<n;i++){
            dp[i][i]= 0;       
        }
        for(int len=2;len<=n-1;len++){
            for(int i=1;i<=n-len;i++){
                int j=i+len-1;
                dp[i][j]=Integer.MAX_VALUE;
                for(int k=i;k<=j-1;k++){
                    int cost1=dp[i][k];
                    int cost2=dp[k+1][j];
                    int cost3=arr3[i-1]*arr3[k]*arr3[j];
                    dp[i][j]=Math.min(dp[i][j],cost1+cost2+cost3);
                }
            }
        }
        return dp[1][n-1];
    }

    public static int minPartition(int nums[]){
        int n=nums.length;
        int sum=0;       
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        int w=sum/2;
        int dp[][]=new int[n+1][w+1];
        //INITIALIZATION
        for(int i=0;i<dp.length;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<dp[0].length;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<w+1;j++){
                if(nums[i-1]<=j){
                                        //include                  //exclude
                    dp[i][j]=Math.max(nums[i-1]+dp[i-1][j-nums[i-1]],dp[i-1][j]);
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        int sum1=dp[n][w];
        int sum2=sum-sum1;
        return Math.abs(sum1-sum2);
    
    }

    public static int minJumps(int numss[]){
        int n=numss.length;
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
        dp[n-1]=0;

        for(int i=n-2;i>=0;i--){
            int steps=numss[i];
            int ans=Integer.MAX_VALUE;
            for(int j=i+1;j<=i+steps  && j<n;j++){
                if(dp[j]!=-1){
                    ans=Math.min(ans,dp[j]+1);
                }
            }
            if(ans!=Integer.MAX_VALUE){
                dp[i]=ans;
            }
        }
        return dp[0];
    }
    public static void main(String args[]){
        // int n=5;
        // int f[]=new int[n+1]; //initially stores 0,0,0,0 in array
        // System.out.println(fibonacci(n,f));
        // System.out.println( fibTabu( n));

        //climb stairs
        int n=5; 
        int ways[]=new int[n+1];  //0,0,0,0
        Arrays.fill(ways,-1);    //-1,-1,-1,-1
        System.out.println(countWays( n,ways));
        System.out.println(countWaysTabu( n));

        //0-1 knapsack
        int val[]={15,14,10,45,30};
        int wt[]={2,5,1,3,4};
        int w=7;
        //System.out.println(knapsack(val, wt, w, val.length));
        //memoization
        int dp[][]= new int[val.length+1][w+1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        //System.out.println(knapsack(val, wt, w, val.length,dp));
        System.out.println(knapsackTab(val,wt, w));

        //target sum
        int arr[]={4,2,7,1,3};
        int sum=10;
        System.out.println(targetSumSubset( arr,sum));

        //unbounded knapsack
        int val1[]={15,14,10,45,30};
        int wt1[]={2,5,1,3,4};
        int w1=7;
        System.out.println(unboundedKnapsack( val1, wt1, w1));

        //coin change
        int coins[]={1,2,3};
        int sum2=4; 
        System.out.println(coinChange( coins, sum2));

        //rod cutting(like unbounded knapsack)
        int length[]={1,2,3,4,5,6,7,8};
        int price[]={1,5,8,9,10,17,17,20};
        int totRod=8;
        System.out.println(rodCutting( length, price, totRod));

        //lcs (recursion)
        String str1="abcdge";
        String str2="abedg";
        int n1=str1.length();
        int m=str2.length();
        System.out.println(lcs( str1, str2,str1.length() ,str2.length() ));
        //memoization
        int dpp[][]=new int[n1+1][m+1];
        for(int i=0;i<n1+1;i++){
            for(int j=0;j<m+1;j++){
                dpp[i][j]=-1;

            }
        }
        System.out.println(lcs2( str1,str2,  n1,  m,  dpp));
        //tabu
        System.out.println(lcsTabu(str1, str2));

        //longest common substring
        String str11="ABCDE";
        String str22="ABGCE";
        System.out.println(longestCommonSubstring( str11, str22));

        //longest common subsequence
        int arr1[]={50,3,10,7,40,80};
        System.out.println(longestCommonSubsequence(arr1));

        //edit distance
        String word1="intention";
        String word2="execution";
        System.out.println(editDist(word1, word2));

        //wildcard matching
        // String s="baaabab";
        // String p="*****ba*****ab";  //true
        String s="abc";
        String p="**d"; // false
        System.out.println(isMatch( s, p));

        //catalan
        int n2=4;
        System.out.println(catalanRec( n2));
        //memo
        int dppp[]=new int[n2+1];
        Arrays.fill(dppp,-1);

        System.out.println(catalanMem( n2, dppp));
        //tabulation
        System.out.println(catalanTabu( n2));

        //counting trees
        int n3=3;
        System.out.println(countBST( n3));

        //mountain ranges
        int n4=4;
        System.out.println(mountainRanges( n4));

        //mcm
        int arr3[]={1,2,3,4,3};
        int n5=arr.length;
        System.out.println(mcm(arr3,1, n5-1));
        //memoization
        int ddp[][]=new int[n5][n5];
        for(int i=0;i<n5;i++){
            Arrays.fill(ddp[i],-1);
        }
        System.out.println(mcmMemo(arr3, 1, n5-1, ddp));
        //tabu
        System.out.println(mcmTabu( arr3));

        //minimum partitioning(variation of 0-1 knapsack )
        int nums[]={1,6,11,5};
        System.out.println(minPartition(nums));

        //min array jumps
        int numss[]={2,3,1,1,4};
        System.out.println(minJumps( numss));

    }
}
