import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        double principal;
        double rate;
        int timeCompounded;
        int years;
        double amount;

        System.out.print("Enter the principal amount : ");
        principal = input.nextDouble();

        System.out.print("Enter the intrest rate (in %) :");
        rate = input.nextDouble();

        System.out.print("Enter the number of times compounded per year : ");
        timeCompounded = input.nextInt();

        System.out.print("Enter tha number of years : ");
        System.out.print("Enter tha number of years : ");
        years = input.nextInt();

        amount = principal * Math.pow(1+rate / timeCompounded , timeCompounded * years);

        System.out.printf("The amount after %d years is %.2f",years,amount);
        input.close();

    }
}
