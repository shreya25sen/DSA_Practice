//1(rev str)
// public class revstr1{
//     public static void printRev(String str,int indx){
//         if(indx==0){
//             System.out.println(str.charAt(indx));
//             return;
//         }
//         System.out.print(str.charAt(indx));
//         printRev(str,indx-1);
//     }
//     public static void main(String args[]){
//         String str="abcd";
//         printRev(str,str.length()-1);
//     }
// }

//2.occurance of a var
// public class Occ{
//     public static int first=-1;
//     public static int last=-1;
//     public static void findOcc( String str,int indx,char element){
//         if(indx==str.length()){
//             System.out.println(first);
//             System.out.println(last);
//             return;

//         }
//         char currChar=str.charAt(indx);
//         if(currChar==element){
//             if(first==-1){
//                 first=indx;
//             }else{
//                 last=indx;
//             }
//         }
//         findOcc(str,indx+1,element);
//     }
//     public static void main(String args[]){
//         String str="aaabbbbccdfffg";
//         findOcc(str,0,'b');

//     }
// }

public class Occ{
    public static boolean isSorted(int arr[],int indx){
        if(arr[indx]==arr.length-1){
            return true;
        }
        if(arr[indx]< arr[indx+1]){
            return isSorted(arr,indx+1) ;
        }else{
            return false;
        }
    }
    public static void main(String args[]){
        int arr[]={1,3};
        System.out.println(isSorted(arr,0));
    }

}
