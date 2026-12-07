class Movie {

    String movieName;

    double ticketPrice;

    int availableSeats;

    int bookedSeats;

    Movie(String name, double price, int seats) {

        movieName = name;

        ticketPrice = price;

        availableSeats = seats;

        bookedSeats = 0;

    }

    void bookTickets(int count) {

        if (count > availableSeats) {

            System.out.println("Not enough seats available");

        } else {

            availableSeats = availableSeats - count;

            bookedSeats = bookedSeats + count;

            System.out.println("Booked " + count + " tickets Total Amount: " + (count * ticketPrice));

        }

    }

    void cancelTickets(int count) {

        if (count > bookedSeats) {

            System.out.println("Cannot cancel more than booked seats");

        } else {

            bookedSeats = bookedSeats - count;

            availableSeats = availableSeats + count;

            System.out.println("Cancelled " + count + " tickets");

        }

    }

    void displayAvailableSeats() {

        System.out.println("Movie: " + movieName + " Price: " + ticketPrice + " Available: " + availableSeats + " Booked: " + bookedSeats);

    }

}

public class MovieTicketBooking {

    public static void main(String[] args) {

        Movie m1 = new Movie("Vikram", 200, 10);

        m1.displayAvailableSeats();

        m1.bookTickets(4);

        m1.displayAvailableSeats();

        m1.bookTickets(8);

        m1.cancelTickets(2);

        m1.displayAvailableSeats();

    }

}

