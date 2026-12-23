class LoanTest {

    public static void main(String[] args) {

        PersonalLoan p1 = new PersonalLoan(400000, 5);
        PersonalLoan p2 = new PersonalLoan(700000, 5);

        HomeLoan h1 = new HomeLoan(1500000, 10);
        HomeLoan h2 = new HomeLoan(2500000, 10);


        System.out.println("Personal Loan 1");
        System.out.println("Rate = " + p1.GetRate());
        System.out.println("EMI = " + p1.GetEMI());
        System.out.println("Tax = " + p1.getTax());

        System.out.println();


        System.out.println("Personal Loan 2");
        System.out.println("Rate = " + p2.GetRate());
        System.out.println("EMI = " + p2.GetEMI());
        System.out.println("Tax = " + p2.getTax());

        System.out.println();


        System.out.println("Home Loan 1");
        System.out.println("Rate = " + h1.GetRate());
        System.out.println("EMI = " + h1.GetEMI());
        System.out.println("Discount = " + h1.getDiscount());

        System.out.println();


        System.out.println("Home Loan 2");
        System.out.println("Rate = " + h2.GetRate());
        System.out.println("EMI = " + h2.GetEMI());
        System.out.println("Discount = " + h2.getDiscount());


        // Polymorphic array

        Loan[] loans = {p1, p2, h1, h2};

        System.out.println();
        System.out.println("Total EMI = "
                + LoanUtility.GetTotalEmi(loans));

        System.out.println("Total Tax = "
                + LoanUtility.GetTotalTax(loans));

        System.out.println("Total Discount = "
                + LoanUtility.GetTotalDiscount(loans));
    }
}