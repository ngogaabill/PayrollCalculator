import java.util.Scanner;

public class PayrollCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter number of hours worked: ");
        double hoursWorked = scanner.nextDouble();
        System.out.print("Enter your pay rate: ");
        double payRate = scanner.nextDouble();
        double grossPay;
        if (hoursWorked <= 40) {
            grossPay = hoursWorked * payRate;
            System.out.println("Your gross pay is :" + grossPay);
        } else {
            grossPay = (hoursWorked * payRate) + ((hoursWorked - 40) * 1.5);
            System.out.println("Your gross pay is :" + grossPay);
        }

    }
}
