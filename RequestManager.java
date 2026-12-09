import java.util.ArrayList;

public class RequestManager {

    ArrayList<BloodRequest> requests = new ArrayList<>();
    int nextRequestId = 501;

    public void createRequest(String patient, String group,
            String hospital, String city, int units) {

        if (patient.trim().isEmpty() || hospital.trim().isEmpty()
                || city.trim().isEmpty()
                || !group.matches("A\\+|A-|B\\+|B-|AB\\+|AB-|O\\+|O-")
                || units <= 0) {
            System.out.println("Invalid request details!");
            return;
        }

        BloodRequest request = new BloodRequest(
                nextRequestId++, patient, group,
                hospital, city, units);

        requests.add(request);

        System.out.println("Emergency Request Created!");
    }

    public void viewRequests() {
        if (requests.isEmpty()) {
            System.out.println("No Emergency Requests!");
            return;
        }

        for (BloodRequest r : requests) {
            r.display();
        }
    }

    public void updateStatus(int id, String status) {
        for (BloodRequest r : requests) {
            if (r.requestId == id) {
                r.status = status;
                System.out.println("Request Status Updated!");
                return;
            }
        }

        System.out.println("Request Not Found!");
    }
}