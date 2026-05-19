import java.util.*;
public class BitManipulaion{
    public static void oddEven(int n){
        int bitMask=1;
        if((n&bitMask)==0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }
        
    }

    public static void main(String args[]){
        System.out.println(8 | 6);

        oddEven(3);
        oddEven(11);
        oddEven(8);
    }
}
