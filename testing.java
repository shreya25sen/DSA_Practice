import java.util.*;
import java.util.Arrays;
class testing{
    public static int [] twoSum(int arr[], int tgt){
        int ans[]=new int[2];
        ans[0]=ans[1]=-1;
        int n=arr.length;
        HashMap<Integer, Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            int num=arr[i];
            int moreNeed=tgt-num;
            if(mp.containsKey(moreNeed)){
                ans[0]=mp.get(moreNeed);
                ans[1]=i;
            }
            mp.put(arr[i],i);
        }
        return ans;
    }
    public static int[] removedup(int arr[]){
        HashSet<Integer> set=new HashSet<>();
        int indx=0;
        for(int i=0;i<arr.length;i++){
            if(!set.contains(arr[i])){
                set.add(arr[i]);
                arr[indx++]=arr[i];
            }
        }
        return Arrays.copyOf(arr,indx);
    }

    public static int longestUniqueSeq(String s){
        int left=0, right=0;
        if(s.length()==0){
            return 0;
        }
        if(s.length()==1){
            return 1;
        }
        int maxLength=0;
        boolean [] visited=new boolean[256];

        while(right< s.length()){
            while(visited[s.charAt(right)]){
                visited[s.charAt(left)]=false;
                left++;
            }
            visited[s.charAt(right)]=true;
            maxLength=Math.max(maxLength, right-left+1);
            right++;
        }
        return maxLength;
    }

    public static int[] factorArray(int num){
        int factCount=0;
        for(int i=1;i<=num;i++){
            if(num%i ==0){
                factCount++;
            }
        }
        int resFactor[]=new int[factCount];
        int indx=0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                resFactor[indx++]=i;
            }
        }
        return resFactor;
    }
    public static int findKEle(int resFactor[],int k){
        if(k>=0 && k<resFactor.length){
            return resFactor[k];
        }else{
            return -1;
        }
    }
    public static void calcScores(int nums[]){
        int p1_score=0;
        int p2_score=0;
        boolean p1_turn=true;
        while(nums.length>0){
            int picked=nums[0];
            if(p1_turn){
                p1_score+=nums[0];
            }else{
                p2_score+=nums[0];
            }
            nums=Arrays.copyOfRange(nums, 1, nums.length);
            if(picked%2==0 &&nums.length>0){
                for(int i=0;i<nums.length/2;i++){
                    int temp=nums[i];
                    nums[i]=nums[nums.length-1-i];
                    nums[nums.length-1-i]=temp;
                }
            }
            p1_turn=!p1_turn;
        }
        System.out.println(p1_score+" "+p2_score);
    }
    public static void main(String args[]){
        // int arr[]={2,7,11,15};
        // int tgt=9;
        // int res[]=twoSum(arr, tgt);
        // if(res[0]!=-1){
        //     System.out.println("Indices are : "+res[0]+" , "+res[1]);
        // }else{
        //     System.out.println("do not add up to the sum");
        // }
        // String s="geekforgeeks";
        // System.out.print(longestUniqueSeq(s));
        // int arr[]={1,2,2,3,4,4,5,5,6};
        // int res[]=removedup(arr);
        // for(int i=0;i<res.length;i++){
        //     System.out.print(res[i]+" ");
        // }
        // int num=78;
        // int k=3;
        // int result[]=factorArray(num);
        // System.out.println("the factors of the number are : ");
        // for(int i=0;i<result.length;i++){
        //     System.out.print(result[i]+" ");
        // }
        // int eleAtK=findKEle(result,k);
        // System.out.println("element at k position is: "+eleAtK );
        int[] nums1 = {1, 2, 4, 3};
        int[] nums2 = {4, 3, 1, 2};

        System.out.print("Scores for nums1: ");
        calcScores(nums1);

        System.out.print("Scores for nums2: ");
        calcScores(nums2);

        


    }
  
}
   