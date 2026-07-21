import java.util.Scanner;

public class CinemaBookingSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("--- Cinema System Setup ---");
        System.out.print("Enter number of rows for the cinema: ");
        int totalRows = input.nextInt();
        System.out.print("Enter number of seats per row (columns): ");
        int totalCols = input.nextInt();

        System.out.print("Enter number of movies: ");
        int numMovies = input.nextInt();
        input.nextLine(); 

        String[] movieNames = new String[numMovies];
        for (int i = 0; i < numMovies; i++) {
            System.out.print("Enter name for movie #" + (i + 1) + ": ");
            movieNames[i] = input.nextLine();
        }

        char[][] seats = new char[totalRows][totalCols];
        initializeSeats(seats);

        int choice;
        while (true) {
            displayMainMenu();
            choice = input.nextInt();

            if (choice == 0) {
                System.out.println("Thank you for using our Cinema Booking System. Goodbye!");
                break;
            }

            switch (choice) {
                case 1:
                    displaySeats(seats);
                    break;
                case 2:
                    bookSeat(seats, input);
                    break;
                case 3:
                    cancelBooking(seats, input);
                    break;
                case 4:
                    showAllMovies(movieNames);
                    break;
                case 5:
                    showSeatStatistics(seats);
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        input.close();
    }

    public static void displayMainMenu() {
        System.out.println("\n= CINEMA MENU =");
        System.out.println("1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show All Movies");
        System.out.println("5. Show Available & Booked Seats");
        System.out.println("0. Exit");
        System.out.println("==");
        System.out.print("Choose an option: ");
    }

    public static void initializeSeats(char[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    public static void displaySeats(char[][] seats) {
        System.out.println("\n--- Screen Direction (Front) ---");
        System.out.print("      ");
        for (int j = 1; j <= seats[0].length; j++) {
            System.out.print("[" + j + "] ");
        }
        System.out.println();

        for (int i = 0; i < seats.length; i++) {
            System.out.print("Row " + (i + 1) + ": ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(" " + seats[i][j] + "  ");
            }
            System.out.println();
        }
    }

  
    public static void bookSeat(char[][] seats, Scanner input) {
        System.out.print("Enter seat number (Ex: 12 for Row 1, Seat 2): ");
        int seatNumber = input.nextInt();

     
        int rowInput = seatNumber / 10;
        int colInput = seatNumber % 10;

        int r = rowInput - 1;
        int c = colInput - 1;

     
        if (r < 0 || r >= seats.length || c < 0 || c >= seats[0].length) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[r][c] == 'X') {
            System.out.println("This seat is already booked! Please choose another one.");
        } else {
            seats[r][c] = 'X';
            System.out.println("Successfully booked Row " + rowInput + ", Seat " + colInput);
            
            checkOccupancyStatus(seats);
        }
    }

    public static void cancelBooking(char[][] seats, Scanner input) {
        System.out.print("Enter seat number to cancel (Ex: 12): ");
        int seatNumber = input.nextInt();

        int rowInput = seatNumber / 10;
        int colInput = seatNumber % 10;

        int r = rowInput - 1;
        int c = colInput - 1;

        if (r < 0 || r >= seats.length || c < 0 || c >= seats[0].length) {
            System.out.println("Invalid Seat.");
            return;
        }

        if (seats[r][c] == 'O') {
            System.out.println("This seat is not currently booked.");
        } else {
            seats[r][c] = 'O';
            System.out.println("Successfully cancelled booking for Row " + rowInput + ", Seat " + colInput);
        }
    }

    public static void showAllMovies(String[] movieNames) {
        System.out.println("\n--- Current Movies Showing ---");
        for (int i = 0; i < movieNames.length; i++) {
            System.out.println((i + 1) + ". " + movieNames[i]);
        }
    }

    public static void showSeatStatistics(char[][] seats) {
        int booked = 0;
        int available = 0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'X') {
                    booked++;
                } else {
                    available++;
                }
            }
        }

        System.out.println("\n--- Seat Statistics ---");
        System.out.println("Total Booked Seats   : " + booked);
        System.out.println("Total Available Seats: " + available);
    }

    public static void checkOccupancyStatus(char[][] seats) {
        int totalSeats = seats.length * seats[0].length;
        int bookedSeats = 0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'X') {
                    bookedSeats++;
                }
            }
        }

        double occupancyRate = ((double) bookedSeats / totalSeats) * 100;
        if (occupancyRate > 80.0) {
            System.out.println("Warning: Almost Full (Occupancy is " + String.format("%.1f", occupancyRate) + "%)");
        }
    }
}
