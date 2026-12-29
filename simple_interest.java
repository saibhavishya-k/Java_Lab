import java.util.Scanner;
public class simple_interest {
   public static void main(String[] args) {
    Scanner Myobj = new Scanner(System.in);
    System.out.println("Enter the Principle value:");
    double Principle = Myobj.nextDouble();
    System.out.println("Enter the rate value:");
    double Rate = Myobj.nextDouble();
    System.out.println("Enter the time in seconds");
    int Time = Myobj.nextInt();
    double Simple_Interest = (Principle*Time*Rate)/100;
    System.out.println("Simple Interest is :" + Simple_Interest);
    Myobj.close();
   }
}
