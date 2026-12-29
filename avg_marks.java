import java.util.Scanner;
public class avg_marks {
    public static void main (String args[]) {
        Scanner Myobj =  new Scanner(System.in);
        System.out.println("Enter the marks of Student1:");
        float Marks1 = Myobj.nextFloat();
        System.out.println("Enter the marks of the Student 2:");
        float Marks2 = Myobj.nextFloat();
        System.out.println("Enter the marks of the Student 3:");
        float Marks3 = Myobj.nextFloat();
        System.out.println("Enter the marks of the Student 4:");
        float Marks4 = Myobj.nextFloat();
        System.out.println("Enter the marks of the Student 5:");
        float Marks5 = Myobj.nextFloat();
        double Avg_marks = (Marks1+Marks2+Marks3+Marks4+Marks5)/5;
        System.out.println("The average marks of the five students is:" + Avg_marks);
        //you can store and add float values inside a double variable without any errors or extra syntax
        Myobj.close();
    }
}
