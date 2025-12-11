import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("|===> Hipotekārā kredīta kalkulators <===|\n");

        int totalCreditSum = (int) readInput("Ievadiet kredīta summu: ", 1_000, 1_000_000);
        float yearlyPercentageRate = readInput("Ievadiet gada procentu likmi (%): ", 0, 20);
        int years = (int) readInput("Ievadiet periodu gados: ", 1, 30);

        MortgageCalculator calculator2025 =
                new MortgageCalculator(totalCreditSum, yearlyPercentageRate, years);

        double monthlyPayment = calculator2025.calculateMonthlyPayment();

        System.out.println("Ikmēneša maksājums: " + monthlyPayment + " EUR");

        scanner.close();
    }

    public static float readInput(String prompt, int lowerLimit, int upperLimit) {
        System.out.print(prompt);
        float input;

        while (true) {
            input = scanner.nextFloat();
            if (input > lowerLimit && input < upperLimit) {
                return input;
            }
            System.out.print("Ievadiet vērtību norādītajās robežās: ");
        }
    }
}
