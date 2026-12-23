package metours;

@LuxuryTax
public class EconomyTours implements Tourism {
    private double dailyRate() {
        double rate = 500.0;
        LuxuryTax tax = EconomyTours.class.getAnnotation(LuxuryTax.class);
        if (tax != null) {
            rate += rate * tax.value() / 100.0;
        }
        return rate;
    }

    @Override
    public double getTotalRent(int days, int noPersons) {
        validate(days, noPersons);
        double total = dailyRate() * days * noPersons;
        if (days > 6) {
            total *= 0.90;
        } else if (days > 3) {
            total *= 0.95;
        }
        return total;
    }

    public double getTotalRentForSenior(int days, int noPersons) {
        return getTotalRent(days, noPersons) * 0.90;
    }

    public double getTotalRentForWomen(int days, int noPersons) {
        return getTotalRent(days, noPersons) * 0.92;
    }

    private void validate(int days, int noPersons) {
        if (days <= 0 || noPersons <= 0) {
            throw new IllegalArgumentException("Days and number of persons must be greater than zero.");
        }
    }
}
