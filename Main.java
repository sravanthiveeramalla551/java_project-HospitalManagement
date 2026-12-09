import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DonorManager donorManager = new DonorManager();
        RequestManager requestManager = new RequestManager();

        System.out.println("===== BLOOD DONOR FINDER LOGIN =====");

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        if (!username.equals("admin") ||
                !password.equals("admin123")) {
            System.out.println("Invalid Login!");
            sc.close();
            return;
        }

        System.out.println("Login Successful!");

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Register Donor");
            System.out.println("2. View Donors");
            System.out.println("3. Search Donor");
            System.out.println("4. Update Availability");
            System.out.println("5. Delete Donor");
            System.out.println("6. Create Emergency Request");
            System.out.println("7. View Requests");
            System.out.println("8. Update Request Status");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Blood Group: ");
                    String group = sc.nextLine().toUpperCase();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("City: ");
                    String city = sc.nextLine();

                    donorManager.registerDonor(
                            name, age, group, phone, city);
                    break;

                case 2:
                    donorManager.viewDonors();
                    break;

                case 3:
                    System.out.print("Blood Group: ");
                    String searchGroup = sc.nextLine().toUpperCase();

                    System.out.print("City: ");
                    String searchCity = sc.nextLine();

                    donorManager.searchDonor(
                            searchGroup, searchCity);
                    break;

                case 4:
                    System.out.print("Donor ID: ");
                    int donorId = Integer.parseInt(sc.nextLine());

                    donorManager.updateAvailability(donorId);
                    break;

                case 5:
                    System.out.print("Donor ID: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    donorManager.deleteDonor(deleteId);
                    break;

                case 6:
                    System.out.print("Patient Name: ");
                    String patient = sc.nextLine();

                    System.out.print("Blood Group: ");
                    String blood = sc.nextLine().toUpperCase();

                    System.out.print("Hospital: ");
                    String hospital = sc.nextLine();

                    System.out.print("City: ");
                    String requestCity = sc.nextLine();

                    System.out.print("Units Required: ");
                    int units = Integer.parseInt(sc.nextLine());

                    requestManager.createRequest(
                            patient, blood, hospital,
                            requestCity, units);

                    System.out.println("Matching donors:");
                    donorManager.searchDonor(blood, requestCity);
                    break;

                case 7:
                    requestManager.viewRequests();
                    break;

                case 8:
                    System.out.print("Request ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Status (Pending/Fulfilled/Cancelled): ");
                    String status = sc.nextLine();

                    if (status.equalsIgnoreCase("Pending")
                            || status.equalsIgnoreCase("Fulfilled")
                            || status.equalsIgnoreCase("Cancelled")) {
                        requestManager.updateStatus(id, status);
                    } else {
                        System.out.println("Invalid Status!");
                    }
                    break;

                case 9:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}