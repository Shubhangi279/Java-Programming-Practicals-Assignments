package metours;

@LuxuryTax
public class PremiumTours implements Tourism {
    private double dailyRate() {
        double rate = 1200.0;
        LuxuryTax tax = PremiumTours.class.getAnnotation(LuxuryTax.class);
        if (tax != null) {
            rate += rate * tax.value() / 100.0;
        }
        return rate;
    }

    @Override
    public double getTotalRent(int days, int noPersons) {
        validate(days, noPersons);
        return applyDiscounts(dailyRate() * days * noPersons, days, noPersons);
    }

    public double getTotalRentForSenior(int days, int noPersons) {
        validate(days, noPersons);
        double seniorRate = dailyRate() * 0.75;
        return applyDiscounts(seniorRate * days * noPersons, days, noPersons);
    }

    public double getTotalRentForWomen(int days, int noPersons) {
        return getTotalRent(days, noPersons) * 0.92;
    }

    private double applyDiscounts(double total, int days, int noPersons) {
        if (days > 6) {
            total *= 0.95;
        } else if (days > 3) {
            total *= 0.97;
        }
        if (noPersons > 4) {
            total *= 0.95;
        }
        return total;
    }

    private void validate(int days, int noPersons) {
        if (days <= 0 || noPersons <= 0) {
            throw new IllegalArgumentException("Days and number of persons must be greater than zero.");
        }
    }
}
