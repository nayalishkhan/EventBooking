import java.util.ArrayList;

public class Event {
    private String name;
    private String date;
    private ArrayList<Seat> seats = new ArrayList<>();

    public Event(String name, String date, int regular, int vip) {
        this.name = name;
        this.date = date;
        int num = 1;
        for (int i = 0; i < vip; i++) {
            seats.add(new VIPSeat(num++));
        }
        for (int i = 0; i < regular; i++) {
            seats.add(new RegularSeat(num++));
        }
    }

    public String getName() {
        return name;
    }

    public void showSeats() {
        System.out.println("\n--- " + name + " (" + date + ") ---");
        for (Seat s : seats) {
            System.out.println("Seat " + s.getNumber() + " [" + s.getType() + "] Rs."
                    + s.getPrice() + " - " + (s.isBooked() ? "BOOKED" : "Available"));
        }
    }

    public boolean reserveSeat(int seatNo) {
        for (Seat s : seats) {
            if (s.getNumber() == seatNo) {
                if (s.isBooked()) {
                    return false;
                }
                s.book();
                System.out.println("Ticket confirmed! Seat " + seatNo + " Price: Rs." + s.getPrice());
                return true;
            }
        }
        return false;
    }

    public boolean cancelSeat(int seatNo) {
        for (Seat s : seats) {
            if (s.getNumber() == seatNo && s.isBooked()) {
                s.cancel();
                return true;
            }
        }
        return false;
    }
}