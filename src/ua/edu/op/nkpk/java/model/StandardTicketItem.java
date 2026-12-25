package ua.edu.op.nkpk.java.model;

/**
 * Звичайний квиток як спадкоємець абстрактного класу CinemaItem.
 */
public class StandardTicketItem extends CinemaItem {
    private final int seatNumber;

    public StandardTicketItem(String title, double basePrice, int seatNumber) {
        super(title, basePrice);
        if (seatNumber <= 0) {
            throw new IllegalArgumentException("Seat number must be positive");
        }
        this.seatNumber = seatNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    @Override
    public double calculatePrice() {
        return basePrice;
    }

    @Override
    public String getSummary() {
        return super.getSummary() + ", seat=" + seatNumber + ", total=" + calculatePrice();
    }
}