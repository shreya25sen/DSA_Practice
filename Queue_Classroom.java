import java.util.LinkedList;
import java.util.*;

public class Queue_Classroom{
    public static void printNonRepeating(String str){
        int freq[]=new int[26]; //a-z
        Queue<Character>q=new LinkedList<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            q.add(ch);
            freq[ch-'a']++;

            while(!q.isEmpty() && freq[q.peek()-'a']>1){
                q.remove(); 
            }
            if(q.isEmpty()){
                System.out.print(-1+" ");
            }else{
                System.out.print(q.peek()+" ");
            }
        }
        System.out.println();
    }

    public static void interleave(Queue<Integer> q){
        Queue<Integer>firstHalf=new LinkedList<>();
        int size=q.size();
        for(int i=0;i<size/2;i++){
            firstHalf.add(q.remove());
        }
        while(!firstHalf.isEmpty()){
            q.add(firstHalf.remove());
            q.add(q.remove());
        }
    }

    public static void reverse(Queue<Integer>q){
        Stack<Integer> s=new Stack<>();
        while(!q.isEmpty()){
            s.push(q.remove());
        }
        while(!s.isEmpty()){
            q.add(s.pop());
        }
    }
    public static void main(String args[]){
        // String str="aabccxb";
        // printNonRepeating(str);

        // //interleave
        // Queue<Integer> q=new LinkedList<>();
        // q.add(1);
        // q.add(2);
        // q.add(3);
        // q.add(4);
        // q.add(5);
        // q.add(6);
        // q.add(7);
        // q.add(8);
        // q.add(9);
        // q.add(10);
        
        // interleave(q);

        // while(!q.isEmpty()){
        //     System.out.print(q.remove()+" ");
        // }
        // System.out.println();
        // q.add(1);
        // q.add(2);
        // q.add(3);
        // q.add(4);
        // q.add(5);
        // reverse(q);
        // while(!q.isEmpty()){
        //     System.out.print(q.remove()+" ");
        // }
        // System.out.println();
        Deque<Integer> deque=new LinkedList<>();
        deque.add(1);
        deque.add(2);
        deque.addLast(3);
        deque.addFirst(0);
        deque.addLast(4);
        System.out.println(deque);
        deque.removeFirst();
        System.out.println(deque);
        deque.removeLast();
        System.out.println(deque);

        System.out.println("first ele :="+deque.getFirst());
        System.out.println("last ele :="+deque.getLast());
            
        

        
    }
}