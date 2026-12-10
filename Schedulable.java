public interface Schedulable {

    void book(String customerName, String serviceName);

    void cancelBooking();
}
