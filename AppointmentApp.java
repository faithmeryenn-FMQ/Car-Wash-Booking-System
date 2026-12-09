import java.util.Scanner;

public class AppointmentApp {

    private Service[] services;
    private TimeSlot[] slots;
    private Scanner input;

    public AppointmentApp() {

        input = new Scanner(System.in);

        services = new Service[] {
            new BasicService("S01", "Basic Car Wash", 150, 30),
            new PremiumService("S02", "Premium Car Wash", 300, 45),
            new BasicService("S03", "Basic SUV Wash", 200, 40),
            new PremiumService("S04", "Premium SUV Wash", 400, 60)
        };

        slots = new TimeSlot[] {
            new TimeSlot(1, "8:00 AM"),
            new TimeSlot(2, "9:00 AM"),
            new TimeSlot(3, "10:00 AM"),    
            new TimeSlot(4, "11:00 AM"),
            new TimeSlot(5, "1:00 PM"),
            new TimeSlot(6, "2:00 PM")
        };
    }

    public static void main(String[] args) {

        AppointmentApp app = new AppointmentApp();
        app.run();
    }

    public void run() {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     CAR WASH BOOKING SYSTEM");
            System.out.println("================================");
            System.out.println("[1] View Services and Slots");
            System.out.println("[2] Book Appointment");
            System.out.println("[0] Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    displayServices();
                    displaySlots();
                    break;

                case 2:
                    bookAppointment();
                    break;

                case 0:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid menu choice!");
            }

        } while (choice != 0);
    }

         public void displayServices() {

        System.out.println("\n========== CAR WASH SERVICES ==========");

        for (Service service : services) {

            System.out.println("Code: " + service.getCode());
            System.out.println("Service: " + service.getName());
            System.out.println("Duration: " + service.getDuration() + " minutes");
            System.out.printf("Fee: PHP %.2f%n", service.computeFee());
            System.out.println("---------------------------------------");
        }
    }

    public void displaySlots() {

        System.out.println("\n========== AVAILABLE TIME SLOTS ==========");

        for (TimeSlot slot : slots) {

            String status = slot.isTaken() ? "Taken" : "Open";

            System.out.println(
                slot.getSlotNumber() + ". " +
                slot.getTime() + " - " + status
            );
        }
    }
         public void bookAppointment() {

        displayServices();

        System.out.print("\nEnter service code: ");
        String serviceCode = input.nextLine();

        Service selectedService = null;

        for (Service service : services) {

            if (service.getCode().equalsIgnoreCase(serviceCode)) {
                selectedService = service;
                break;
            }
        }

        if (selectedService == null) {
            System.out.println("Invalid service code!");
            return;
        }

        System.out.println("Selected Service: " + selectedService.getName());

            public void bookAppointment() {

    displayServices();

    System.out.print("\nEnter service code: ");
    String serviceCode = input.nextLine();

    Service selectedService = null;
    for (Service service : services) {
        if (service.getCode().equalsIgnoreCase(serviceCode)) {
            selectedService = service;
            break;
        }
    }

    if (selectedService == null) {
        System.out.println("Invalid service code!");
        return;
    }

    System.out.println("Selected Service: " + selectedService.getName());

    displaySlots();

    System.out.print("\nEnter slot number: ");
    int slotNumber = input.nextInt();
    input.nextLine();

    TimeSlot selectedSlot = null;
    for (TimeSlot slot : slots) {
        if (slot.getSlotNumber() == slotNumber) {
            selectedSlot = slot;
            break;
        }
    }

    if (selectedSlot == null) {
        System.out.println("Invalid slot number!");
        return;
    }

    if (selectedSlot.isTaken()) {
        System.out.println("Sorry, that slot is already taken!");
        return;
    }

    System.out.print("Enter customer name: ");
    String customerName = input.nextLine();

    selectedSlot.book(customerName, selectedService.getName());

    System.out.println("\n====== BOOKING CONFIRMED ======");
    System.out.println("Customer: " + customerName);
    System.out.println("Service: " + selectedService.getName());
    System.out.println("Time: " + selectedSlot.getTime());
    System.out.printf("Total Fee: PHP %.2f%n", selectedService.computeFee());
    System.out.println("===============================");

    public void book(String customerName, String serviceName) {
    this.taken = true;
    this.customerName = customerName;
    this.serviceName = serviceName;
}
}

        displaySlots();

        System.out.print("\nEnter slot number: ");
        int slotNumber = input.nextInt();
        input.nextLine();

        TimeSlot selectedSlot = null;

        for (TimeSlot slot : slots) {

            if (slot.getSlotNumber() == slotNumber) {
                selectedSlot = slot;
                break;
            }
        }

        if (selectedSlot == null) {
            System.out.println("Invalid slot number!");
            return;
        }

        if (selectedSlot.isTaken()) {
            System.out.println("Sorry, that slot is already taken!");
            return;
        }

        System.out.print("Enter customer name: ");
        String customerName = input.nextLine();

        selectedSlot.book(customerName, selectedService.getName());

        System.out.println("\n====== BOOKING CONFIRMED ======");
        System.out.println("Customer: " + customerName);
        System.out.println("Service: " + selectedService.getName());
        System.out.println("Time: " + selectedSlot.getTime());
        System.out.printf("Total Fee: PHP %.2f%n", selectedService.computeFee());
        System.out.println("===============================");
    }
}
    
