import java.util.*;
public class IBM{
    public static String compressedStr(String s){
        StringBuilder compStr=new StringBuilder();
        for(int i=0;i<s.length()-1;i+=2){
            char ch=s.charAt(i);
            int count=Character.getNumericValue(s.charAt(i+1));

            while(count>0){
                compStr.append(ch);
                count--;
            }
        }
        return compStr.toString();
    }
    public static String revComp(String s){
        StringBuilder compStr=new StringBuilder();
        int count=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
            }else{
                compStr.append(s.charAt(i-1)).append(count);
                count=1;
            }
        }
        compStr.append(s.charAt(s.length() - 1)).append(count);

        return compStr.toString();
    }
    // PROG 1 - dec to bin
    // static void dectobin(int n){
    //     int bin[]=new int[1000];
    //     int i=0;
    //     while(n>0){
    //         bin[i]= n%2;
    //         n=n/2;
    //         i++;
    //     }
    //     for(int j=i-1;j>=0;j--){
    //         System.out.print(bin[j]);
    //     }
    // }
    // public static void main(String args[]){
    //     int n=17;
    //     System.out.println("decimal-"+n);
    //     System.out.print("binary-");
    //     dectobin(n);
    // }
    
    //PROG 2 - fibo tri
    // static void fibo(int N,int f[]){
    //     f[1]=1;
    //     f[2]=1;
    //     for(int i=3;i<=N;i++){
    //         f[i]=f[i-1]+f[i-2];
    //     }
    // }
    // static void fiboTri(int n){
    //     int N=(n*(n+1))/2;
    //     int f[]=new int[N+1];
    //     fibo(N,f);

    //     int fibno=1;
    //     for(int i=1;i<=n;i++){
    //         for(int j=1;j<=i;j++){
    //             System.out.print(f[fibno++]+" ");
    //         }
    //         System.out.println();      
    //     }
    // }
    // public static void main(String args[]){
    //     int n=5;
    //     fiboTri(n);
    // }

    //prog 4-- nth armstrong no
    // static int fibs(int n){
    //     if(n==0)
    //         return 0;
    //     else if(n==1 || n==2)
    //         return 1;
    //     else
    //         return fibs(n-1)+fibs(n-2);
    // }
    // public static void main(String args[]){
    //     int n=9;
    //     System.out.println(fibs(n));

    //prog5- hcf
    // static int hcf(int x, int y){
    //     int min=Math.min(x,y);
    //     if(x%min==0 && y%min==0){
    //         return min;
    //     }
    //     for(int i=min/2;i>=2;i--){
    //         if(x%i==0 && y%i==0)
    //             return i;
    //     }
    //     return 1;
    // }
    // public static void main(String args[]){
    //     int x=12, y=15;
    //     System.out.println(hcf(x,y));
    // }

    //prog8-rev no
    // public static int rev_no(int n){
    //     int num=0;
    //     while(n!=0){
    //         int p=n%10;
    //         num=num*10+p;
    //         n=n/10;
    //     }
    //     return num;
    // }
    // public static void main(String args[]){
    //     int n=4562;
    //     System.out.println(rev_no(n));
    // }

    //prog 9-- string palindrome
    // static boolean isPali(String s){
    //     int i=0,j=s.length()-1;
    //     while(i<j){
    //         if(s.charAt(i)!=s.charAt(j))
    //             return false;
    //         i++;
    //         j--;
    //     }
    //     return true;
    // }
    // public static void main(String args[]){
    //     String s="sosa";
    //     if(isPali(s))
    //         System.out.println("palindrome");
    //     else
    //         System.out.println("not palindrome");
    // }

    //prog 10-- prime no
    // static boolean isPrime(int n){
    //     if(n<=1)
    //         return false;
    //     for(int i=2;i<n;i++)
    //         if(n%i==0)
    //             return false;     
    //         return true;
    // }
    // static void print_Prime(int n){
    //     for(int i=2;i<=n;i++)

    //         if(isPrime(i))
    //             System.out.println(i+" ");
    // }
    // public static void main(String args[]){
    //     int n=13;
    //     print_Prime(n);
    // }
    
    //prog11-- sum of digits
    // public static void main(String args[]){
    //     int n=1234;
    //     int sum=0;
    //     int d=n;
    //     while(d!=0){
    //         int p=d%10;
    //         sum+=p;
    //         d=d/10;
    //     }
    //     System.out.println(sum);
    // }

    //prog 12-- concatenate 2 strings
    // public static void main(String args[]){
    //     String s="ABC"+" "+"UGH";
    //     System.out.println(s);
    // }

    //prog 13-- lcm of 2 nos   !!!!check
    // static int hcf(int x,int y){
    //     int min=Math.min(x,y);
    //     if(x%min==0 && y%min==0){
    //         return min;
    //     }
    //     for(int i=min/2;i>2;i--){
    //         if(x%i==0 && y%i==0)
    //             min=i;
            
    //     }
    //     return min;
    // }
    // public static void find_lcm(int x,int y){
    //     int lcm=(x*y)/(hcf(x,y));
    //     System.out.println(lcm);
    // }
    // public static void main(String args[]){
    //     int x=12,y=27;
    //     find_lcm(x,y);
    // }

    //prog 16-- reverse a string
    // public static void main(String args[]){
    //     String str="shreya", rts=" ";
    //     char ch;
    //     for(int i=0;i<str.length();i++){
    //         ch=str.charAt(i);
    //         rts=ch+rts;
    //     }
    //     System.out.println("reversed is ="+ rts);
    // }

    //prog 17-- largest among 3 nos
    public static void main(String args[]){
        // int a=10,b=11,c=12;
        // if(a>=b && a>=c)
        //     System.out.println("greatest is "+a);
        // if(b>=a && b>=c)
        //     System.out.println("greatest is "+b);
        // if(c>=a && c>=b)
        //     System.out.println("greatest is "+c);
        Scanner sc=new Scanner(System.in);
        System.out.println("enter alphanumeric string: ");
        String s=sc.nextLine();
        //System.out.println("compressed string is: "+compressedStr(s));
        System.out.println(compressedStr(s));
    }


}


    


  
    
