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

        int choice = -1;

        do {
            System.out.println("\n================================");
            System.out.println("     CAR WASH BOOKING SYSTEM");
            System.out.println("================================");
            System.out.println("[1] View Services and Slots");
            System.out.println("[2] Book Appointment");
            System.out.println("[0] Exit");
            System.out.print("Enter choice: ");

           if (input.hasNextInt()) {
            choice = input.nextInt();
            input.nextLine();
        } else {
             System.out.println("Invalid input! Please enter a number.");
             input.nextLine();
            choice = -1;
            continue;
            }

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
            if (slot.isTaken()) {
                System.out.println(" Customer: " + slot.getCustomerName());
                System.out.println(" Service: " + slot.getServiceName());
            }
        }
    }
            public void bookAppointment() {

        displayServices();
        
        String serviceCode;
        Service selectedService = null;

        while (selectedService == null) {
            System.out.print("\nEnter service code: ");
            serviceCode = input.nextLine();
        
        for (Service service : services) {
            if (service.getCode().equalsIgnoreCase(serviceCode)) {
                selectedService = service;
                break;
            }
        }

        if (selectedService == null) {
             System.out.println("Invalid service code! Please try again.");
        }
    }

        System.out.println("Selected Service: " + selectedService.getName());

        TimeSlot selectedSlot = null;
            while (selectedSlot == null) {
             displaySlots();

        System.out.print("\nEnter slot number: ");

         if (input.hasNextInt()) {
            int slotNumber = input.nextInt();
            input.nextLine();

          for (TimeSlot slot : slots) {
            if (slot.getSlotNumber() == slotNumber) {
                selectedSlot = slot;
                break;
            }
        }   
             if (selectedSlot == null) {
            System.out.println("Invalid slot number! Please try again.");
        } else if (selectedSlot.isTaken()) {
            System.out.println("Sorry, that slot is already taken! Choose another slot.");
            selectedSlot = null;
        }
        } else {
            System.out.println("Invalid input! Please enter a number.");
            input.nextLine();
            
        }
    }
            
        String customerName;

        while (true) {
        System.out.print("Enter customer name: ");
        customerName = input.nextLine().trim();
        
            if (customerName.isEmpty() || !customerName.matches("[a-zA-Z ]+")){
                System.out.println(" Invalid input! Please enter a valid customer name. ");
            }else{
                break;
            }
            }

        Schedulable booking = selectedSlot;
        booking.book(customerName, selectedService.getName());

        System.out.println("\n====== BOOKING CONFIRMED ======");
        System.out.println("Customer: " + customerName);
        System.out.println("Service: " + selectedService.getName());
        System.out.println("Time: " + selectedSlot.getTime());
        double baseFee = selectedService.getBaseFee();
        double additionalFee = selectedService.computeFee() - baseFee;
        System.out.printf("Base Fee: PHP %.2f%n", baseFee);
        System.out.printf("Additional Fee: PHP %.2f%n", additionalFee);
        System.out.printf("Total Fee: PHP %.2f%n", selectedService.computeFee());
        System.out.println("===============================");
        displaySlots();
    }
}