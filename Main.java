import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("|===> Hipotekārā kredīta kalkulators <===|\n");
        // System.out.print("Ievadiet kredīta summu: ");

        float totalCreditSum = readInput("ievaiet kredita summu: ", lowerLimit: 1000, upperLimit: 7000);
        float yearlyPercentageRate = readInput("ievaiet procentu summu: ");
        float years = readInput("ievaiet periodu summu: ", lowerLimit: 1, upperLimit: 30);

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



        double monthlyPayment = calculateMortgage(totalCreditSum, yearlyPercentageRate, years);

        System.out.println("Ikmēneša maksājums: " + monthlyPayment + " EUR");

        scanner.close();
    }

    public static double calculateMortgage(int creditSum, float yearlyRate, int years) {

        final byte MONTH_IN_YEAR = 12;
        final byte PERCENT = 100;

        int months = years * MONTH_IN_YEAR;
        float monthlyRate = yearlyRate / PERCENT / MONTH_IN_YEAR;

        double futureValueInterestFactor = Math.pow((1 + monthlyRate), months);

        double monthlyMortgagePayment =
                creditSum * (monthlyRate * futureValueInterestFactor) / (futureValueInterestFactor - 1);

        return Math.round(monthlyMortgagePayment * 100d) / 100d;
    }

    public static float readInput(String prompt, int lowerLimit, int upperLimit){
        System.out.print(prompt);
        float input = 0;
        while (true) {
            if (input > lowerLimit && input < upperLimit ) {
                break;
            }
            input = scanner.nextFloat();

        }

        return yearlyPercentageRate;
    }
}
