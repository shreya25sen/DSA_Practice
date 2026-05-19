//implementing multiple inheritance
interface Walk{
    void walk();
}
interface Swim{
    void swim();
}
class Duck implements Walk, Swim{
    public void walk(){
        System.out.println("walking");
    }
    public void swim(){
        System.out.println("swimimg");
    }
}
class Mm{
    public static void main(String args[]){
        Duck d=new Duck();
        d.walk();
        d.swim();
    }
}
