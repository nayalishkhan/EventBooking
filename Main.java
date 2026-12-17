import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Event e = new Event("Music Concert", "25-12-2026", 5, 2);
        int choice;

        do {
            System.out.print("\n1. Show Seats\n2. Book Seat\n3. Cancel Seat\n0. Exit\nChoice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    e.showSeats();
                    break;
                case 2:
                    System.out.print("Seat number: ");
                    int bookNo = sc.nextInt();
                    if (!e.reserveSeat(bookNo)) {
                        System.out.println("Seat unavailable!");
                    }
                    break;
                case 3:
                    System.out.print("Seat number: ");
                    int cancelNo = sc.nextInt();
                    if (!e.cancelSeat(cancelNo)) {
                        System.out.println("Unable to cancel this seat!");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}