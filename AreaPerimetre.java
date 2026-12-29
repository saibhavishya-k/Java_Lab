import java.util.Scanner;
class AreaPerimetre {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter the length and breadth ");
        System.out.println("Enter the length: ");
        double Length = Myobj.nextDouble();
        System.out.println("Enter the breadth: ");
        double Breadth = Myobj.nextDouble();
        double Area = Length * Breadth;
        double Perimeter = 2 * (Length + Breadth);
        System.out.println("Area of rectangle is: " + Area);
        System.out.println("Perimeter of rectangle is: " + Perimeter);  
        Myobj.close();
    }
}