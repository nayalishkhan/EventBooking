public class RegularSeat extends Seat {

    public RegularSeat(int number) {
        super(number);
    }

    @Override
    public double getPrice() {
        return 1000;
    }

    @Override
    public String getType() {
        return "Regular";
    }
}