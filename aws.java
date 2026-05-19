import java.util.*;
public class aws{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        String result=" ";

        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='e'){
                result+="i";
            }else{
                result+=str.charAt(i);
            }
        }
        System.out.print(result);
        String mail=sc.next();
        String email=" ";

        for(int i=0;i<mail.length();i++){
            if(mail.charAt(i)=='@'){
                break;
            }else{
                email+=mail.charAt(i);
            }
        }
        System.out.print(email);


    }
}
