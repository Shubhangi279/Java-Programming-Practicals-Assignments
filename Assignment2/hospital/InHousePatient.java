package hospital;

public class InHousePatient extends Patient {

    private double discount;

    public InHousePatient() {
        discount = 10;
    }

    public InHousePatient(int patientId, int bedType, int days) {
        super(patientId, bedType, days);
        discount = 10;
    }

    public double getPricePerDay() {
        return super.getPriceperDay();
    }

    public int getPatientID() {
        return super.getPatientId();
    }

    public int getBedType() {
        return super.getBedtype();
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    @Override
    public double getBill() {
        double bill = super.getBill();
        return bill - (bill * discount / 100);
    }
}
