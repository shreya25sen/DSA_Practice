class Complex2{
    private double real,img;
    Complex2(double real,double img){
        this.real=real;
        this.img=img;
    }
    Complex2(){
        //real=0;
        //img=0;
    }
    public void show(){
        System.out.println(real+"+"+img+"i");
    }
}

public class Prog7ConstructorOvrld {
    public static void main(String args[]){
        Complex2 c1=new Complex2(3,4);
        c1.show();
        Complex2 c2=new Complex2();
        c2.show();
    }
}
