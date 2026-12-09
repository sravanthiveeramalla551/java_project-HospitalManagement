public class BloodRequest {
    int requestId;
    String patientName;
    String bloodGroup;
    String hospital;
    String city;
    int units;
    String status;

    public BloodRequest(int requestId, String patientName,
            String bloodGroup, String hospital,
            String city, int units) {

        this.requestId = requestId;
        this.patientName = patientName;
        this.bloodGroup = bloodGroup;
        this.hospital = hospital;
        this.city = city;
        this.units = units;
        this.status = "Pending";
    }

    public void display() {
        System.out.println("\nRequest ID: " + requestId);
        System.out.println("Patient: " + patientName);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Hospital: " + hospital);
        System.out.println("City: " + city);
        System.out.println("Units: " + units);
        System.out.println("Status: " + status);
    }
}