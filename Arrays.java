import java.util.*;
public class Arrays {
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int marks[]=new int[size];

        for(int i=0;i<size;i++){
            marks[i]=sc.nextInt();
        }
        int x=sc.nextInt();

        for(int i=0;i<marks.length;i++){
            if(marks[i]==x){
                System.out.println("No. found at: "+i+"rd");
            }
        }
    }

    public static void sort(char[] ch) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'sort'");
    }
}

           

