public class Donor {
    int id;
    String name;
    int age;
    String bloodGroup;
    String phone;
    String city;
    boolean available;

    public Donor(int id, String name, int age,
                 String bloodGroup, String phone, String city) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.city = city;
        this.available = true;
    }

    public void display() {
        System.out.println("\nDonor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Phone: " + phone);
        System.out.println("City: " + city);
        System.out.println("Availability: " +
                (available ? "Available" : "Unavailable"));
    }
}