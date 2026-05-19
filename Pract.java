import java.util.*;
public class Pract{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //int num=sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                int sum=i+j;
                if(sum%2==0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
            }
            System.out.println();
               
                //num++;

                //if(i==1||j==1||i==n||j==m){
                    //System.out.print("*");
                //}else{
                    //System.out.print(" ");
                //}
            //}
            //for(int j=1;j<=i;j++){
                //System.out.print("*");
            //}
            //System.out.println();
        }
    }
}
        
       
    

