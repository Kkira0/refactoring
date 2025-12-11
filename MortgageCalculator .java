import java.io.*;

public class MortgageCalculator{
    private int years;
    private int totalCreditSum;
    private float yearlyPercentageRate;

    MortgageCalculator(int totalCreditSum, float yearlyPercentageRate, int years){
        this.years = years;
        this.totalCreditSum = totalCreditSum;
        this.yearlyPercentageRate = yearlyPercentageRate;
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
}