import java.util.*;
class surf_area{
    int h,d,w;
    surf_area(int height, int depth, int width ){
        this.h = height;
        this.d = depth;
        this.w = width;
    }

    surf_area(int height){
        this.h = height;
        Scanner sc = new Scanner(System.in);
        d= sc.nextInt();
        w= sc.nextInt();
        System.out.println("area"+(d+w));
    }

    surf_area(int height, int width){
        this.h = height;
        this.w = width;
    }

    public surf_area() {

    }

    int area(int height, int width){
        int ar = width*height;
        System.out.println("AREA of rectangle"+ar);
        return ar;
    }
    int area(int width, int height, int depth){
        int arr = (1/2)*width*height*depth;
        System.out.println("AREA of triangle "+arr);
        return arr;
    }
    int area(int height){
        int arr1 = height*height;
        System.out.println("AREA of square "+arr1);
        return arr1;
    }
    void area(double r){
        double ar3 = 3.14*r*r;
        System.out.println("AREA of circle"+ar3);
    }
}


public class prog2 {
    public static void main(String args[]){
        int a, b,c;
        surf_area ob = new surf_area();
        a = ob.area(4,5);
        b = ob.area(4,5,5);
        c = ob.area(4);
        ob.area(4.5);


    }
}