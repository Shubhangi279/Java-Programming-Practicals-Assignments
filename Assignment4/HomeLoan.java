class HomeLoan extends Loan implements Discountable {

    HomeLoan(double p, float n) {
        super(p, n);
    }

    @Override
    public float GetRate() {
    if (GetPrinciple() <= 2000000)
        return 10;
    else
        return 12;
}

    @Override
    public double getDiscount() {

        return GetEMI() * 3 / 100;
    }
}