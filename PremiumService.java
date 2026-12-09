public class PremiumService extends Service {

    public PremiumService(String code, String name, double baseFee, int duration) {
        super(code, name, baseFee, duration);
    }

    @Override
    public double computeFee() {
        return getBaseFee() + 50;
    }
}
