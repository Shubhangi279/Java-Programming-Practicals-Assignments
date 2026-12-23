public class BankTest {

    public static void main(String[] args) {

        // Sample inputs
        double principle = 10000;
        double rate = 5;
        double period = 2;

        // Calling static methods of Bank class
        double simpleInterest = Bank.getSI(principle, rate, period);
        double compoundInterest = Bank.getCI(principle, rate, period);

        // Printing results
        System.out.println("Principal: " + principle);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Period: " + period + " years");

        System.out.println("Simple Interest: " + simpleInterest);
        System.out.println("Compound Interest: " + compoundInterest);
    }
}
