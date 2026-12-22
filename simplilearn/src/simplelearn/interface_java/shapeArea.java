import java.util.Scanner;

class ShapeArea implements Area {

    Scanner kb = new Scanner(System.in);

    @Override
    public void Square() {
        System.out.print("Enter square side: ");
        double s = kb.nextDouble();

        double area = s * s;

        System.out.println("Area of Square: " + area);
    }

    @Override
    public void Circle() {
        System.out.print("Enter circle radius: ");
        double r = kb.nextDouble();

        double area = Math.PI * r * r;

        System.out.println("Area of Circle: " + area);
    }

    @Override
    public void Rectangle() {
        System.out.print("Enter rectangle length: ");
        double l = kb.nextDouble();

        System.out.print("Enter rectangle breadth: ");
        double b = kb.nextDouble();

        double area = l * b;

        System.out.println("Area of Rectangle: " + area);
    }

    @Override
    public void Oval() {
        System.out.print("Enter major radius: ");
        double a = kb.nextDouble();

        System.out.print("Enter minor radius: ");
        double b = kb.nextDouble();

        double area = Math.PI * a * b;

        System.out.println("Area of Oval: " + area);
    }

    public static void main(String[] args) {

        ShapeArea geometry = new ShapeArea();

        geometry.Square();
        geometry.Circle();
        geometry.Rectangle();
        geometry.Oval();

        geometry.kb.close();
    }
}
