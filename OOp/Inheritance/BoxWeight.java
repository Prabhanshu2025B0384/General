package Inheritance;

public class BoxWeight extends Box {
    double weight;

    // Default constructor
    public BoxWeight() {
        // Calls Box() default constructor implicitly or explicitly with super()
        this.weight = -1;
    }

    // Constructor with dimensions and weight
    public BoxWeight(double l, double h, double w, double weight) {
        super(l, h, w); // Calls the Box(double l, double h, double w) constructor
        //this is calling the parent class constructor
        this.weight = weight;
    }
}