public class TaxCalculator {

    public static double calculateTax(double income, double ex1, double ex2) {

        double taxableAmount = income - ex1 - ex2;

        if (taxableAmount < 0) {
            taxableAmount = 0;
        }
        double tax = taxableAmount * 0.10;

        return tax;
    }
}
