class LoanUtility {

    static double GetTotalEmi(Loan[] loans) {

        double total = 0;

        for (Loan l : loans) {
            total = total + l.GetEMI();
        }

        return total;
    }

    static double GetTotalTax(Loan[] loans) {

        double total = 0;

        for (Loan l : loans) {

            if (l instanceof PersonalLoan) {
                PersonalLoan p = (PersonalLoan) l;
                total = total + p.getTax();
            }
        }

        return total;
    }

    static double GetTotalDiscount(Loan[] loans) {

        double total = 0;

        for (Loan l : loans) {

            if (l instanceof HomeLoan) {
                HomeLoan h = (HomeLoan) l;
                total = total + h.getDiscount();
            }
        }

        return total;
    }
}