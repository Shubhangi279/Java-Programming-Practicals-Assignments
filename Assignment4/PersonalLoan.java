class PersonalLoan extends Loan implements Taxable {

    PersonalLoan(double p, float n) {
        super(p, n);
    }

    @Override
    public float GetRate() {
    if (GetPrinciple() <= 500000)
        return 15;
    else
        return 16;
}

    @Override
    public double getTax() {

        return GetEMI() * 10 / 100;
    }
}