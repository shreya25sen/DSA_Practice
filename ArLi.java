import java.util.ArrayList;
//import java.util.*;
public class ArLi{
    public static void main(String args[]){
        ArrayList<Integer>list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        // int ele=list.get(2);
        // System.out.println(ele);

        // list.remove(3);

        // list.set(2,0);

        // list.add(2,0);

        // list.contains(1);
        // System.out.println(list.contains(1));
        // System.out.println(list.contains(11));

        System.out.println(list);
        System.out.println(list.size());

        //print eles of array
        // for(int i=0;i<list.size();i++){
        //     System.out.print(list.get(i)+" ");
        // }
        // System.out.println();

         //print eles of array
         for(int i=list.size()-1;i>=0;i--){
            System.out.print(list.get(i)+" ");
        }
        System.out.println();

        

    }
}