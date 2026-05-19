import java.util.*;
public class oops{
    public static void main(String args[]){
        // Cat c=new Cat();
        Student s=new Student();
        s.SchName="spbds";
        //System.out.println(s.SchName);

        Student s1=new Student();
        //s1.SchName="jbm";
        System.out.println(s1.SchName);

        Student s2=new Student();
        s2.SchName="jmn";
        //System.out.println(s2.SchName);
        
    }       
}
// abstract class Animal{
//     String col;
//     Animal(){
//         System.out.println("animal constructor is called");
//     }
//     void eat(){
//         System.out.println("eats");
//     }
//     abstract void walk();
// }
// class Horse extends Animal{
//     Horse(){
//         System.out.println("horse constructor is called");
//     }
//     void walk() {
//         System.out.println("walks on 4 legs");
//     }
// }
// class Cat extends Animal{
//     Cat(){
//         System.out.println("cat constructor is called");
//     }
//     void walk(){
//         System.out.println("walks on 4");
//     }
// }
// class Penguin extends Animal{
//     Penguin(){
//         System.out.println("penguin constructor is called");
//     }  
//     void walk() {
//         System.out.println("walks on 2 legs");
//     }
// }
class Student{
    String name;
    int roll;

    static String SchName;
    
    void setName(String name){
        this.name=name;
    }
    String getName(String name){
        return this.name;
    }
    void setRoll(int roll){
        this.roll=roll;
    }
    int getRoll(int roll){
        return this.roll;
    }

}

    

    