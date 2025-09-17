import java.util.Scanner;
public abstract class Shapes {
    public abstract double calculateArea();


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose a shape:");
        System.out.println("1 = Circle");
        System.out.println("2 = Rectangle");
        System.out.println("3 = Triangle");
        System.out.print("Enter your choice (1-3): ");

        int choice = scanner.nextInt();
        Shapes shapes = null;

        switch (choice) {
            case 1:
                System.out.print("Enter the radius of the circle: ");
                double radius = scanner.nextDouble();
                shapes = new Shapes(radius);
                break;

            case 2:
                System.out.print("Enter the length of the rectangle: ");
                double length = scanner.nextDouble();
                System.out.print("Enter the width of the rectangle: ");
                double width = scanner.nextDouble();
                shapes = new Rectangle(length, width);
                break;

            case 3:
                System.out.print("Enter the base of the triangle: ");
                double base = scanner.nextDouble();
                System.out.print("Enter the height of the triangle: ");
                double height = scanner.nextDouble();
                shapes = new Triangle(base, height);
                break;

            default:
                System.out.println("Invalid choice!");
                scanner.close();
                return;
        }

        // Calculate and display area
        double area = shapes.calculateArea();
        System.out.printf("The area is: area");

        scanner.close();
    }
}