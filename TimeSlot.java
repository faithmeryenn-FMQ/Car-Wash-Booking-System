public class TimeSlot implements Schedulable{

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
    @Override
    public void book(String customerName, String serviceName) {
        this.customerName = customerName;
        this.serviceName = serviceName;
        this.taken = true;
    }
    @Override
    public void cancelBooking() {
        this.customerName = "";
        this.serviceName = "";
        this.taken = false;
    }
}