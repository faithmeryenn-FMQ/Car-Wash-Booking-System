public abstract class Service {

    private String code;
    private String name;
    private double baseFee;
    private int duration;

    public Service(String code, String name, double baseFee, int duration) {
        this.code = code;
        this.name = name;
        this.baseFee = baseFee;
        this.duration = duration;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public int getDuration() {
        return duration;
    }

    public abstract double computeFee();
}