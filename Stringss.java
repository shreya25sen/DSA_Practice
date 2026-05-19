import java.util.*;
public class Stringss{
    public static void main(String args[]){
        // StringBuilder sb=new StringBuilder("Shreya");
        // System.out.println(sb);

        // System.out.println(sb.charAt(1));

        // // sb. setCharAt(1,'o');
        // // System.out.println(sb);

        // sb.insert(5,'a');
        // System.out.println(sb);

        // // sb.delete(0,3);
        // // System.out.println(sb);

        // sb.append('a');
        // sb.append('h');
        // sb.append("  hahaha");
        // System.out.println(sb);

        
        StringBuilder sb=new StringBuilder("Shreya");
        
        for(int i=0;i<sb.length()/2;i++){
            int front= i;
            int back= sb.length()-1-i;

            char frontChar=sb.charAt(front);
            char backChar=sb.charAt(back);

            sb.setCharAt(front,backChar);
            sb.setCharAt(back,frontChar);

            System.out.println(sb);
        }
    }
}
