 class Box {
    private int height;
    private int width;
    private int depth;

    //Default constructor
    // Box() {
    //     height = 0;
    //     width = 0;
    //     depth = 0;
    // }

    // Parameterized constructor with three parameters
     Box(int h, int w, int d) {
        this.height = h;
        this.width = w;
        this.depth = d;
    }

    // Parameterized constructor with one parameter
    public Box(int i) {
        height = width = depth = i;
    }

    // Member function to calculate total surface area
    public int calculateSurfaceArea() {
        return 2 * (height * width + width * depth + depth * height);
    }
}

// Demo class
public class BoxDemo {
    public static void main(String[] args) {
        // Creating two objects of the Box class using different constructors
        Box box1 = new Box(1,2,3);           // Default constructor
        Box box2 = new Box(3, 4, 5);    // Parameterized constructor with three parameters
        Box box3 = new Box(2);          // Parameterized constructor with one parameter

        // Displaying the surface area for each box
        System.out.println("Surface Area of Box 1: " + box1.calculateSurfaceArea());
        System.out.println("Surface Area of Box 2: " + box2.calculateSurfaceArea());
        System.out.println("Surface Area of Box 3: " + box3.calculateSurfaceArea());
    }
}

