public class TransitCalculator {
    private int days;
    private int rides;

    private static final double PAY_PER_RIDE = 2.75;
    private static final double SEVEN_DAY_UNLIMITED = 33.00;
    private static final double THIRTY_DAY_UNLIMITED = 127.00;

    private static final String[] OPTIONS = {
        "Pay-per-ride",
        "7-day Unlimited",
        "30-day Unlimited"
    };

    public TransitCalculator(int days, int rides) {
        this.days = days;
        this.rides = rides;
    }

    public double unlimited7Price() {
        int numPasses = (int) Math.ceil((double) days / 7);
        double totalCost = numPasses * SEVEN_DAY_UNLIMITED;
        return totalCost / rides;
    }

    public double[] getRidePrices() {
        double payPerRidePrice = PAY_PER_RIDE;
        double sevenDayPrice = unlimited7Price();
        double thirtyDayPrice = THIRTY_DAY_UNLIMITED / rides;

        return new double[] {payPerRidePrice, sevenDayPrice, thirtyDayPrice};
    }

    public String getBestFare() {
        double[] prices = getRidePrices();
        double lowestPrice = prices[0];
        int bestIndex = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < lowestPrice) {
                lowestPrice = prices[i];
                bestIndex = i;
            }
        }

        return "You should get the " + OPTIONS[bestIndex] +
               " option at $" + String.format("%.2f", lowestPrice) + " per ride.";
    }

    public static void main(String[] args) {
        TransitCalculator calc1 = new TransitCalculator(26, 54);
        System.out.println(calc1.getBestFare());

        TransitCalculator calc2 = new TransitCalculator(5, 12);
        System.out.println(calc2.getBestFare());
    }
}
