import java.util.ArrayList;
import java.util.Collections;
//import java.util.*;
public class ArLi2{
    public static void swap(ArrayList<Integer>list, int indx1, int indx2){
        int temp=list.get(indx1);
        list.set(indx1,list.get(indx2));
        list.set(indx2,temp);
    }
    public static void main(String args[]){
        ArrayList<Integer>list=new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);

        // int max=Integer.MIN_VALUE;
        // for(int i=0;i<list.size();i++){
            // if(max< list.get(i)){
            //     max=list.get(i);
            // }
        //     max=Math.max(max,list.get(i));
        // }
        // System.out.println("Max element is: "+max);

        //sorting

        System.out.println(list);
        Collections.sort(list);
        System.out.println("sorted list in ascending order is: "+list);

        //reverse order here acts as a comparator fn that decides the logic how sorting needs to be done
        Collections.sort(list,Collections.reverseOrder());
        System.out.println("sorted list in descending order is: "+list);

        int indx1=1, indx2=3;
        System.out.println(list);
        swap(list,indx1,indx2);
        System.out.println(list);
    }
}
        
      