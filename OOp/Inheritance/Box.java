package Inheritance;

public class Box {
    double l;
    double h;
    double w;

    // Default constructor
    Box () {
        this.h = -1;
        this.l = -1;
        this.w = -1;
    }

    // Constructor for a cube (assuming 'side' is meant to be passed once)
    Box (double side) {
        this.w = side;
        this.l = side;
        this.h = side;
    }

    // Constructor for specific dimensions (l, h, w)
    Box(double l, double h, double w) {
        this.l = l;
        this.h = h;
        this.w = w;
    }

    // Copy constructor (inferred from Main.java: Box box2 = new Box(box1); )
    Box(Box other) {
        this.l = other.l;
        this.w = other.w;
        this.h = other.h;
    }
}