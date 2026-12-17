public abstract class Seat {
    protected int number;
    protected boolean booked;

    public Seat(int number) {
        this.number = number;
        this.booked = false;
    }

    public abstract double getPrice();
    public abstract String getType();

    public int getNumber() { return number; }
    public boolean isBooked() { return booked; }
    public void book() { booked = true; }
    public void cancel() { booked = false; }
} 
    

