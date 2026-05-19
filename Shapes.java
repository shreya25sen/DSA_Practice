import java.util.*;
class TwoDFigure
{
double dim1;
double dim2;
TwoDFigure (double dim1, double dim2)
{
this.dim1=dim1;
this.dim2=dim2;
}
}

class Triangle extends TwoDFigure
{
double dim3;
Triangle (double side, double height, double side2)
{
super(side,height);
dim3=side2;
}

double calArea()
{
double s= (dim1+dim2+dim3)/2;
return Math.sqrt(s*(s-dim1)*(s-dim2)*(s-dim3));
}

double calPerimeter()
{
return dim1+dim2+dim3;
}
}

class Rectangle extends TwoDFigure
{
Rectangle (double length, double breadth)
{
super(length, breadth);
}

double calArea()
{
return dim1*dim2;
}

double calPerimeter()
{
return 2*(dim1+dim2);
}
}

class Square extends TwoDFigure
{
Square(double length1, double length2)
{
super(length1,length2);
}

double calArea()
{
return dim1*dim2;
}

double calPerimeter()
{
return 4*dim1;
}
}

public class Shapes
{
public static void main(String args[])
{
Triangle triangle = new Triangle (5,8,9);
System.out.println("Area of Triangle: "+triangle.calArea());
System.out.println("Perimeter of Triangle: "+triangle.calPerimeter());

Rectangle rectangle = new Rectangle (10,8);
System.out.println("Area of Rectangle: "+rectangle.calArea());
System.out.println("Perimeter of Rectangle: "+rectangle.calPerimeter());

Square square = new Square (15,8);
System.out.println("Area of Square: "+square.calArea());
System.out.println("Perimeter of Square: "+square.calPerimeter());
}
}