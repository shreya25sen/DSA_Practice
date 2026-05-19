class Parent{
    void show(){
        System.out.println("showing parent");
    }
    void talk(){
        System.out.println("talking");
    }
}
class Child extends Parent{
    void showing(){
        System.out.println("child show");
    }
    void talking(){
        System.out.println("child talking");     
    }
}
class Overriding{
    public static void main(String args[]){
        Child p=new Child();
        p.show();
        p.talk();
        //Parent c= new Child();
        //c.show();
        p.talking();
    }
}
