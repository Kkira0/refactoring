import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        System.out.print("|===> Hipotekārā kredīta kalkulators <===|\n");
        // System.out.print("Ievadiet kredīta summu: ");

        int totalCreditSum = (int) readInput("ievaiet kredita summu: ", 1_000, 1_000_000);
        float yearlyPercentageRate = readInput("ievaiet procentu summu: ", 0, 20);
        int years = (int) readInput("ievaiet periodu summu: ", 0, 30);


        // System.out.print("Ievadiet gada procentu likmi: ");
        // float yearlyPercentageRate = scanner.nextFloat();

        // int years = 0;

        // while(true){
        //     System.out.print("Ievadiet periodu gados: ");
        //     years = scanner.nextInt();

        //     if (years > 1 && years < 30) {
        //         break;
        //     }
        // }



       MortgageCalculator calculator =
                new MortgageCalculator(totalCreditSum, yearlyPercentageRate, years);

        double monthlyPayment = calculator.calculateMonthlyPayment();

        System.out.println("Ikmēneša maksājums: " + monthlyPayment + " EUR");

        scanner.close();
    }


    public static float readInput(String prompt, int lowerLimit, int upperLimit){
        System.out.print(prompt);
        float input = 0;
        while (true) {
            input = scanner.nextFloat();

            if (input > lowerLimit && input < upperLimit) {
                break;
            }
            System.out.print("Ievadiet vertibu noraditajas robezas.");
        }
        return input;
    }
}
