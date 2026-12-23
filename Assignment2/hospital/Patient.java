package hospital;

public class Patient {

    private int patientId;
    private int bedType;
    private int days;

    public Patient() {
    }

    public Patient(int patientId, int bedType, int days) {
        this.patientId = patientId;
        this.bedType = bedType;
        this.days = days;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getBedtype() {
        return bedType;
    }

    public void setBedType(int bedType) {
        this.bedType = bedType;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public double getPriceperDay() {
        if (bedType == 1) {
            return 500;
        } else if (bedType == 2) {
            return 350;
        } else if (bedType == 3) {
            return 200;
        } else {
            return 250;
        }
    }

    public double getBill() {
        return days * getPriceperDay();
    }
}
