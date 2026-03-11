import java.text.NumberFormat;
import java.util.Scanner;

public class Mortgage {
    public static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Principal: ");
        int principal = scanner.nextInt();
        while (principal < 1000 || principal > 1000000) {
            System.out.println("Prinipal amount should be between 1000 and 1000000");
            System.out.print("Principal: ");
            principal = scanner.nextInt();
        }

        // or we can use infinite loop for validation

        //   while (true) {
        //      System.out.print("Principal: ");
        //      principal = scanner.nextInt();
        //      if (principal >= 1000 || principal <= 1000000)
        //          break;
        //      System.out.println("Principal amount should be between 1000 and 1000000");
        //   }

        System.out.print("Annual Interest Rate: ");
        float annualInterest = scanner.nextFloat();
        while(annualInterest > 30 || annualInterest < 1) {
            System.out.println("Enter interest value greater than zero but less than or equal to 30");
        }
        float monthlyInterest = (annualInterest / 100 ) / 12;

        System.out.print("Period (In Years): ");
        byte periodInYears = scanner.nextByte();
        while(periodInYears > 30 || periodInYears < 1) {
            System.out.println("Enter a value between 1 and 30");
        }
        int periodInMonths = periodInYears * 12;

        double mortgage = (principal * monthlyInterest * Math.pow((1+monthlyInterest),periodInMonths)) /  ((Math.pow((1+monthlyInterest),periodInMonths)) - 1);

        System.out.print("Mortgage: ");
        System.out.println(NumberFormat.getCurrencyInstance().format(mortgage));
    }
}
