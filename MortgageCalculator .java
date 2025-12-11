public class MortgageCalculator {
    private int years;
    private int totalCreditSum;
    private float yearlyPercentageRate;

    private static final byte MONTH_IN_YEAR = 12;
    private static final byte PERCENT = 100;

    public MortgageCalculator(int totalCreditSum, float yearlyPercentageRate, int years) {
        this.years = years;
        this.totalCreditSum = totalCreditSum;
        this.yearlyPercentageRate = yearlyPercentageRate;
    }

    public int getYears() {
        return years;
    }

    public int getTotalCreditSum() {
        return totalCreditSum;
    }

    public float getYearlyPercentageRate() {
        return yearlyPercentageRate;
    }

    public void setYears(int years) {
        this.years = years;
    }

    public void setTotalCreditSum(int totalCreditSum) {
        this.totalCreditSum = totalCreditSum;
    }

    public void setYearlyPercentageRate(float yearlyPercentageRate) {
        this.yearlyPercentageRate = yearlyPercentageRate;
    }

    // ===== APRĒĶINU METODE =====
    public double calculateMonthlyPayment() {
        int months = this.years * MONTH_IN_YEAR;
        float monthlyRate = this.yearlyPercentageRate / PERCENT / MONTH_IN_YEAR;

        double pow = Math.pow(1 + monthlyRate, months);

        double monthlyMortgagePayment =
                this.totalCreditSum * (monthlyRate * pow) / (pow - 1);

        return Math.round(monthlyMortgagePayment * 100d) / 100d;
    }
}
