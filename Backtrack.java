public class Backtrack{
    public static void changeArr(int arr[],int i,int val){
        //base
        if(i==arr.length){
            printArr(arr);
            return;
        }
        //recursion
        arr[i]=val;
        changeArr(arr,i+1,val+1);
        arr[i]=arr[i]-2;
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    //substr

    public static void findSubSets(String str,String ans,int i){
        //base case
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("NULL");
            }else{
            System.out.println(ans);
            }
            return;
        }
        
        //yes choice
        findSubSets(str,ans+str.charAt(i),i+1);

        //no choice
        findSubSets(str,ans,i+1);
    }

    //find permutations

    public static void findPermutation(String str,String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        //recursion
        for(int i=0;i<str.length();i++){
            char curr=str.charAt(i);
            String Newstr=str.substring(0,i)+str.substring(i+1);
            findPermutation(Newstr, ans+curr);
        }
    }
    public static void main(String args[]){
        int arr[]=new int[5];
        changeArr(arr,0,1);
        printArr(arr);
        String str="abc";
        findSubSets(str," ",0);
        findPermutation(str, "");
    }
}
