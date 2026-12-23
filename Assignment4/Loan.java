
public abstract class Loan {

    private double principle;
    private float period;

    public Loan(double principle, float period) {
        this.principle = principle;
        this.period = period;
    }

    public double GetPrinciple() {
        return principle;
    }

    public void SetPrinciple(double principle) {
        this.principle = principle;
    }

    public float GetPeriod() {
        return period;
    }

    public void SetPeriod(float period) {
        this.period = period;
    }

    public abstract float GetRate();

    public double GetEMI() {

        double p = principle;
        double r = GetRate();
        double n = period;

        double emi = p * (1 + r * n / 100) / (12 * n);

        return emi;
    }

    public double Installment() {
        return GetEMI();
    }
}