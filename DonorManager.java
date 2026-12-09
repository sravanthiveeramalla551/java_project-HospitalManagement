import java.util.ArrayList;

public class DonorManager {

    ArrayList<Donor> donors = new ArrayList<>();
    int nextId = 101;

    public void registerDonor(String name, int age,
            String group, String phone, String city) {

        if (age < 18 || age > 65 ||
                !group.matches("A\\+|A-|B\\+|B-|AB\\+|AB-|O\\+|O-") ||
                !phone.matches("\\d{10}")) {
            System.out.println("Invalid donor details!");
            return;
        }

        for (Donor d : donors) {
            if (d.phone.equals(phone)) {
                System.out.println("Phone already registered!");
                return;
            }
        }

        Donor d = new Donor(nextId++, name, age,
                group, phone, city);

        donors.add(d);

        System.out.println("Donor Registered Successfully!");
        System.out.println("Donor ID: " + d.id);
    }

    public void viewDonors() {
        if (donors.isEmpty()) {
            System.out.println("No Donors Found!");
            return;
        }

        for (Donor d : donors) {
            d.display();
        }
    }

    public void searchDonor(String group, String city) {
        boolean found = false;

        for (Donor d : donors) {
            if (d.bloodGroup.equalsIgnoreCase(group)
                    && d.city.equalsIgnoreCase(city)
                    && d.available) {

                d.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Matching Donors Found!");
        }
    }

    public void updateAvailability(int id) {
        for (Donor d : donors) {
            if (d.id == id) {
                d.available = !d.available;
                System.out.println("Availability Updated!");
                return;
            }
        }

        System.out.println("Donor Not Found!");
    }

    public void deleteDonor(int id) {
        for (Donor d : donors) {
            if (d.id == id) {
                donors.remove(d);
                System.out.println("Donor Deleted Successfully!");
                return;
            }
        }

        System.out.println("Donor Not Found!");
    }
}