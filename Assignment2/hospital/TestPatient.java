package hospital;

public class TestPatient {

    public static void main(String[] args) {

        Patient p = new Patient();

        p.setPatientId(101);
        p.setBedType(1);
        p.setDays(5);

        System.out.println("Patient ID: " + p.getPatientId());
        System.out.println("Bed Type: " + p.getBedtype());
        System.out.println("Days: " + p.getDays());
        System.out.println("Price Per Day: " + p.getPriceperDay());
        System.out.println("Patient Bill: " + p.getBill());

        System.out.println();

        InHousePatient hp = new InHousePatient();

        hp.setPatientId(102);
        hp.setBedType(2);
        hp.setDays(5);

        System.out.println("In-House Patient ID: " + hp.getPatientID());
        System.out.println("Bed Type: " + hp.getBedType());
        System.out.println("Days: " + hp.getDays());
        System.out.println("Price Per Day: " + hp.getPricePerDay());
        System.out.println("Discount: " + hp.getDiscount() + "%");
        System.out.println("In-House Patient Bill: " + hp.getBill());
    }
}
