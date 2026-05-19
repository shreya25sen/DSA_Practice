import java.util.*;
public class Strings{
    public static void printLetters(String s){
        for(int i=0;i<s.length();i++){
            System.out.print(s.charAt(i)+" ");
        }
        System.out.println();
    }
    public static boolean pali(String z){
        for(int i=0;i<z.length()/2;i++){
            if(z.charAt(i)==z.charAt(z.length()-1-i)){  
                return true;           
            }
        }
        return false;
    }

    public static double printPath(String p){
        int x=0,y=0;
        for(int i=0;i<p.length();i++){
            char dir=p.charAt(i);

            //south
            if(dir=='S'){
                y--;
            }
            //north
            else if(dir=='N'){
                y++;
            }
            //east
            else if(dir=='E'){
                x++;
            }
            //west
            else{
                x--;
            }
        }
        int X2=x*x;
        int Y2=y*y;
        return Math.sqrt(X2+Y2);
    }

    public static String SubString(String str,int si,int ei){
        String subStr="";
        for(int i=si;i<ei;i++){
            subStr+=str.charAt(i);
        }
        return subStr;
    }

    public static String toUpper(String str1){
        StringBuilder sb=new StringBuilder("");
        char ch=Character.toUpperCase(str1.charAt(0));
        sb.append(ch);
        for(int i=1;i<str1.length();i++){
            if(str1.charAt(i)==' ' && i<str1.length()-1){
                sb.append(str1.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str1.charAt(i)));
            }else{
                sb.append(str1.charAt(i));
            }
        }
        return sb.toString();
    }

    public static String Compress(String str2){
        String strNew="";

        for(int i=0;i<str2.length();i++){
            Integer count=1;
            while(i<str2.length()-1 && str2.charAt(i)==str2.charAt(i+1)){
                count++;
                i++;
            }
            strNew+=str2.charAt(i);
            if(count>1){
                strNew+=count.toString();
            }
        }
        return strNew;
    }
    public static void main(String args[]){
        //Scanner sc=new Scanner(System.in);
        String name;
        //name=sc.next();
        // name=sc.nextLine();
        // System.out.println(name);

        String str2="aaabbcccdd";
        String str1="hi i am shreya sen";
        String a="shreya";
        String b="sen";
        String s="barbie";
        String z="dude";
        String p="NSE";
        String str="helloworld";
        System.out.println(a+" "+b);
        System.out.println(a.length());
        System.out.println(a.charAt(3));
        printLetters(s);
        System.out.println(pali(z));
        System.out.println(printPath(p));
        System.out.println(SubString(str,0,8));

        String fruits[]={"pineapple","guava","apple"};
        String largest=fruits[0];
        for(int i=1;i<fruits.length;i++){
            if(largest.compareTo(fruits[i])<0){
                largest=fruits[i];
            }
        } 
        System.out.println(largest);

        StringBuilder sb=new StringBuilder("");
        for(char ch='a';ch<='z';ch++){
            sb.append(ch);
        }
        System.out.println(sb.length());

        System.out.println(toUpper(str1 ));
        System.out.println(Compress(str2));
    }
}
