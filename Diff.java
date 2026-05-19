abstract class twoDFig{
    int l;
    int h;
    int w;
    abstract double SurfArea();
    abstract double Volume();
}
class Box extends twoDFig{
    Box(int l,int h,int w ){
        this.l=l;
        this.h=h;
        this.w=w;
    }
    double SurfArea(){
        return 2*(l*w+l*h+h*w);
    }
    double Volume(){
        return l*w*h;
    }
}

 public class Diff{
    public static void main(String args[]){
        Box b1=new Box(2,3,4);
        Box b2=new Box(3,4,5);

        double surf1=b1.SurfArea();
        double vol1=b1.Volume();

        double surf2=b2.SurfArea();
        double vol2=b2.Volume();

        System.out.println("Surface area of box 1:"+surf1);
        System.out.println("Surface area of box 2:"+surf2);

        System.out.println(" volume of box 1:"+vol1);
        System.out.println(" volume of box 2:"+vol2);
    }
}




    
