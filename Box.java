public class Box {
    private double length;
    private double width;
    private double height;

    // Default constructor
    public Box() {
        length = 1.0;
        width = 1.0;
        height = 1.0;
    }

    // Parameterized constructor with three parameters
    public Box(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    // Parameterized constructor with two parameters (assuming a square box)
    public Box(double side, double height) {
        this.length = this.width = side;
        this.height = height;
    }

    // Parameterized constructor with one parameter (assuming a cube)
    public Box(double side) {
        this.length = this.width = this.height = side;
    }

    // Display method
    public void display() {
        System.out.println("Box dimensions - Length: " + length + ", Width: " + width + ", Height: " + height);
    }

    public static void main(String[] args) {
        // Creating objects using different constructors
        Box box1 = new Box();                  // Default constructor
        Box box2 = new Box(3.0, 4.0, 5.0);     // Parameterized constructor with three parameters
        Box box3 = new Box(2.5, 3.0);          // Parameterized constructor with two parameters
        Box box4 = new Box(2.0);               // Parameterized constructor with one parameter

        // Displaying the details of each box
        System.out.println("Box 1:");
        box1.display();

        System.out.println("\nBox 2:");
        box2.display();

        System.out.println("\nBox 3:");
        box3.display();

        System.out.println("\nBox 4:");
        box4.display();
    }
}
