public class VIPSeat extends Seat {

    public VIPSeat(int number) {
        super(number);
    }

    @Override
    public double getPrice() {
        return 3000;
    }

    @Override
    public String getType() {
        return "VIP";
    }
}