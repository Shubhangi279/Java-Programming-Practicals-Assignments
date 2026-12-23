public class Bank {

    // Method to calculate Simple Interest
    public static double getSI(double principle, double rate, double period) {
        return (principle * rate * period) / 100;
    }

    // Method to calculate Compound Interest (compounded annually)
    public static double getCI(double principle, double rate, double period) {
        double amount = principle * Math.pow((1 + rate / 100), period);
        return amount - principle;
    }
}
