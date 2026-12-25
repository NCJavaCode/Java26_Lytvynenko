package ua.edu.op.nkpk.java.service;

import ua.edu.op.nkpk.java.model.Movie;
import ua.edu.op.nkpk.java.model.Ticket;

import java.util.Objects;

public class BookingService {

    private static final int MAX_BOOKED_TICKETS = 10;
    private static final double BOOKING_FEE = 20.0;

    // Приклад масиву для демонстрації роботи циклів та пошуку
    private final Ticket[] bookedTickets = new Ticket[MAX_BOOKED_TICKETS];
    private int ticketCount = 0;

    public int getTicketCount() {
        return ticketCount;
    }

    public Ticket bookTicket(Movie movie, int seatNumber, double price) {
        if (movie != null
                && seatNumber > 0
                && seatNumber <= 100
                && !Double.isNaN(price)
                && !Double.isInfinite(price)
                && price >= 0) {

            int freeIndex = -1;
            for (int i = 0; i < bookedTickets.length; i++) {
                if (bookedTickets[i] == null) {
                    freeIndex = i;
                    break;
                }
            }

            if (freeIndex == -1) {
                return null;
            }

            double finalPrice = price + BOOKING_FEE;
            Ticket newTicket = new Ticket(movie, seatNumber, finalPrice);
            bookedTickets[freeIndex] = newTicket;
            ticketCount++;

            return newTicket;
        }
        return null;
    }

    public boolean cancelBooking(Ticket ticket) {
        if (ticket == null) {
            return false;
        }

        int i = 0;
        boolean found = false;

        while (i < bookedTickets.length && !found) {
            if (Objects.equals(bookedTickets[i], ticket)) {
                bookedTickets[i] = null;
                found = true;
                if (ticketCount > 0) {
                    ticketCount--;
                }
            }
            i++;
        }

        return found;
    }

    // Демонстрація конструкції switch за категорією місця
    public double calculateDiscount(int seatCategory) {
        double discount;
        switch (seatCategory) {
            case 1:
                discount = 0.0; // звичайне місце
                break;
            case 2:
                discount = 10.0; // студентське
                break;
            case 3:
                discount = 20.0; // дитяче / пільгове
                break;
            default:
                discount = 0.0;
                break;
        }
        return discount;
    }

    // Статичний поліморфізм (перевантаження методу calculatePrice)
    public double calculatePrice(double basePrice) {
        validatePrice(basePrice);
        return basePrice + BOOKING_FEE;
    }

    public double calculatePrice(double basePrice, double discountPercent) {
        validatePrice(basePrice);
        if (Double.isNaN(discountPercent) || Double.isInfinite(discountPercent)
                || discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 100");
        }
        double discountedBase = basePrice * (1.0 - discountPercent / 100.0);
        return discountedBase + BOOKING_FEE;
    }

    public double calculatePrice(double basePrice, int seatCategory) {
        double discountPercent = calculateDiscount(seatCategory);
        return calculatePrice(basePrice, discountPercent);
    }

    private void validatePrice(double price) {
        if (Double.isNaN(price) || Double.isInfinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be a valid non-negative number");
        }
    }

    // Обробка ArrayIndexOutOfBoundsException при зверненні до масиву
    public Ticket getBookedTicket(int index) {
        try {
            return bookedTickets[index];
        } catch (ArrayIndexOutOfBoundsException e) {
            int maxIndex = bookedTickets.length - 1;
            System.err.println(
                    "Помилка ArrayIndexOutOfBoundsException: вихід за межі масиву bookedTickets. " +
                            "Коректні межі індексів: 0.." + maxIndex +
                            ", некоректний індекс: " + index +
                            ". Деталі: " + e.getMessage()
            );
            return null;
        }
    }

    // Обробка NullPointerException при роботі з об'єктом іншого класу
    public String describeMovie(Movie movie) {
        try {
            return movie.toString();
        } catch (NullPointerException e) {
            System.err.println(
                    "Помилка NullPointerException: відсутній об'єкт (null) класу Movie. " +
                            "Деталі: " + e.getMessage()
            );
            return null;
        }
    }
}