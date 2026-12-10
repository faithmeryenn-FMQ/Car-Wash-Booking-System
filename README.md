Car Wash Service Appointment Booking System

Project Description
A Java-based Car Wash Service Appointment Booking System developed for the Object-Oriented Programming final project. It allows customers to select car wash services and book available time slots.

Group Members
- Jenessis Dave Rosal
- Faith Mariane Quevedo

Section:BSIT 2A

Classes
- `Service` – Abstract parent class containing service information and the abstract `computeFee()` method.
- `BasicService` – Subclass for basic car wash services.
- `PremiumService` – Subclass for premium car wash services with an additional fee.
- `Schedulable` – Interface containing booking and cancellation methods.
- `TimeSlot` – Manages time slot information and booking status.
- `AppointmentApp` – Main class that runs the booking system.

Features
1. View available car wash services and their fees.
2. View available and taken time slots.
3. Book a car wash appointment.
4. Display customer and service information for booked slots.
5. Calculate and display the base fee, additional fee, and total fee.
6. Validate service codes, slot numbers, booking status, and customer names.

 How to Run
1. Open the project folder in VS Code.
2. Open the terminal.
3. Compile the Java files:
   `javac *.java`
4. Run the program:
   `java AppointmentApp`

   Testing

1. The system can be tested using the following scenarios:
2. Compile all Java files using javac *.java.
3. Run the application using java AppointmentApp.
4. View the available services and time slots.
5. Book an appointment using a valid service code and available time slot.
6. Try entering an invalid service code.
7. Try entering an invalid or already taken slot number.
8. Try entering an invalid customer name.
9. Check if the booking summary displays the customer name, service, time slot, base fee, additional fee, and    total fee.

 OOP Concepts Used
- Encapsulation
- Inheritance
- Abstraction
- Polymorphism
- Interface

Class Diagram

![Car Wash Booking System Class Diagram](class%20diagram.drawio-1.png)

Contributions

- Jenessis Dave Rosal
  - Developed the BasicService and PremiumService subclasses.
  - Created the Schedulable interface.
  - Assisted in adding features to AppointmentApp.

- Faith Mariane Quevedo
  - Developed and updated the AppointmentApp class.
  - Integrated and tested the booking functionalities.
  - Prepared the README and class diagram.