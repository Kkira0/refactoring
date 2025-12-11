import java.io.*;

public class MortgageCalculator {
    private int years;
    private int totalCreditSum;
    private float yearlyPercentageRate;

    private static final byte MONTH_IN_YEAR = 12;
    private static final byte PERCENT = 100;

    MortgageCalculator(int totalCreditSum, float yearlyPercentageRate, int years) {
        this.years = years;
        this.totalCreditSum = totalCreditSum;
        this.yearlyPercentageRate = yearlyPercentageRate;
    }

    public

    public double calculateMonthlyPayment() {

        int months = this.years * MONTH_IN_YEAR;
        float monthlyRate = this.yearlyPercentageRate / PERCENT / MONTH_IN_YEAR;

        double pow = Math.pow((1 + monthlyRate), months);

        double monthlyMortgagePayment =
                this.totalCreditSum * (monthlyRate * pow) / (pow - 1);

        return Math.round(monthlyMortgagePayment * 100d) / 100d;
    }
}
