public class BasicService extends Service {

    public BasicService(String code, String name, double baseFee, int duration) {
        super(code, name, baseFee, duration);
    }

    @Override
    public double computeFee() {
        return getBaseFee() + 0;
    }
}