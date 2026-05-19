import java.util.*;
import java.util.PriorityQueue;
public class Heap{
    static class Student implements Comparable<Student>{ //comparable (it is an interface) compares its objects of the student class, here can compare on the basis pf rank or name(alphabetically), we now override this
        String name;
        int rank;

        public Student(String name,int rank){
            this.name=name;
            this.rank=rank;
        }
        @Override
        public int compareTo(Student s2){
            return this.rank-s2.rank;
        }
    }
    public static void main(String args[]){
        //PriorityQueue<Integer>pq=new PriorityQueue<>(Comparator.reverseOrder());
        PriorityQueue<Student>pq=new PriorityQueue<>();

        // pq.add(3);
        // pq.add(4);
        // pq.add(1);
        // pq.add(7);

        pq.add(new Student("A", 4));
        pq.add(new Student("B", 5));
        pq.add(new Student("C", 2));
        pq.add(new Student("D", 12));



        while(!pq.isEmpty()){
            System.out.println(pq.peek().name+" -> "+pq.peek().rank); 
            pq.remove();
        }

    }
}