import java.util.*;
public class RepChar{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println("enter char to find: ");
        char f=sc.next().charAt(0);
        int count=0;
        for(int i=0;i<s.length();i++){
            if(f==s.charAt(i))
                count++;
                
            }
        
        System.out.println(f+"is found"+count+"times");
    }
}