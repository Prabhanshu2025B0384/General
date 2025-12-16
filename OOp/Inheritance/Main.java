package Inheritance;

public class Main {
    public static void main(String[] args) {
        // Box class usage
        Box box1 = new Box(4.6, 7.9, 9.9);
        Box box2 = new Box(box1); // Uses the inferred copy constructor
        System.out.println(box1.l + " " + box1.w + " " + box1.h);

        // BoxWeight class usage
        BoxWeight box3 = new BoxWeight(); // Uses BoxWeight() default constructor
        // Note: The image shows 'new BoxWeight(l: 2, h: 3, w: 4, weight: 8);'
        // This syntax is not standard Java. Assuming it means the following:
        BoxWeight box4 = new BoxWeight(2, 3, 4, 8); // Uses BoxWeight(l, h, w, weight) constructor

        // Output for box3: height (h) from Box default constructor (-1.0) and weight from BoxWeight default constructor (-1.0)
        System.out.println(box3.h + " " + box3.weight);
    }
}