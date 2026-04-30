// Custom Exception 1
class InvalidSeatNumberException extends Exception {
    public InvalidSeatNumberException(String message) {
        super(message);
    }
}

// Custom Exception 2
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Bus class
class Bus {
    private boolean[] seats;  //Array to store seat status
                            //    Index:   0   1   2   3   4
                            //    Seats:  [F] [F] [F] [F] [F]
                            //    false = Available
                            //  true = Booked

    public Bus(int totalSeats) {
        seats = new boolean[totalSeats];
    }

    public void bookSeat(int seatNumber)
            throws InvalidSeatNumberException, SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new InvalidSeatNumberException("Invalid seat number!");
        }

// seat index = 2-1 = 1
// if true → already booked

        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat already booked!");
        }

// bus.bookSeat(2);

// Array becomes:

// [F, T, F, F, F]
        seats[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber + " booked successfully.");
    }

   public void displaySeats() {
    for (int i = 0; i < seats.length; i++) {
        if (seats[i]) {
            System.out.println("Seat " + (i + 1) + " : Booked");
        } else {
            System.out.println("Seat " + (i + 1) + " : Available");
        }
    }
}
}

// Main class
public class Throw_finally_custom5 {
    public static void main(String[] args) {

        Bus b1 = new Bus(10);

        try {
            b1.bookSeat(3);   // valid
            b1.bookSeat(5);   // valid
            b1.bookSeat(3);   // already booked → exception
            b1.bookSeat(15);  // invalid → exception

        } catch (InvalidSeatNumberException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("\n--- Final Seat Status ---");
            b1.displaySeats();
        }
    }
}

//output

/* Seat 3 booked successfully.
Seat 5 booked successfully.
Error: Seat already booked!

--- Final Seat Status ---
Seat 1 : Available
Seat 2 : Available
Seat 3 : Booked
Seat 4 : Available
Seat 5 : Booked
Seat 6 : Available
Seat 7 : Available
Seat 8 : Available
Seat 9 : Available
Seat 10 : Available */