package UNIT5;

public class Circlemain {
    public static void main(String[] args) {
        Circle unitCircle = new Circle();//unit circle
        Circle c = new Circle(5, 6, 10);

        System.out.println(unitCircle.getArea());
        System.out.println(c.getArea());

        System.out.println("The position of circle 2 is: x = "
                + c.getX() + " y = " + c.getY());
        c.translate(-5, 3);
        System.out.println("The position of circle 2 is: x = "
                + c.getX() + " y = " + c.getY());

        double oldR = c.getRadius();
        c.scale(5);
        double newR = c.getRadius();
        System.out.println("Radius before scaling was: " + oldR
                + " radius after scaling is: " + newR);

    }
}
