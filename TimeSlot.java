public class TimeSlot {

    private int slotNumber;
    private String time;
    private boolean taken;
    private String customerName;
    private String serviceName;

    public TimeSlot(int slotNumber, String time) {
        this.slotNumber = slotNumber;
        this.time = time;
        this.taken = false;
        this.customerName = "";
        this.serviceName = "";
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public String getTime() {
        return time;
    }

    public boolean isTaken() {
        return taken;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void book(String customerName, String serviceName) {
        this.customerName = customerName;
        this.serviceName = serviceName;
        this.taken = true;Get-Content TimeSlot.java
    }

    public void cancelBooking() {
        this.customerName = "";
        this.serviceName = "";
        this.taken = false;
    }
}