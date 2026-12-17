import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // List of movies
        ArrayList<Event> movies = new ArrayList<>();
        movies.add(new Event("Avengers: Endgame", "25-12-2026 6:00 PM", 5, 2));
        movies.add(new Event("Interstellar", "25-12-2026 8:30 PM", 5, 2));
        movies.add(new Event("Inception", "26-12-2026 7:00 PM", 5, 2));
        movies.add(new Event("The Dark Knight", "26-12-2026 9:30 PM", 5, 2));

        // Choose a movie once at the start
        System.out.println("--- Available Movies ---");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i).getName());
        }
        System.out.print("Select movie: ");
        int m = sc.nextInt();
        while (m < 1 || m > movies.size()) {
            System.out.print("Invalid choice! Select movie again: ");
            m = sc.nextInt();
        }
        Event e = movies.get(m - 1);

        // Original menu (same as before)
        int choice;
        do {
            System.out.println("\nMovie: " + e.getName());
            System.out.print("1. Show Seats\n2. Book Seat\n3. Cancel Seat\n0. Exit\nChoice: ");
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