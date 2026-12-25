package ua.edu.op.nkpk.java.model;

/**
 * VIP-квиток як спадкоємець абстрактного класу CinemaItem.
 * Розширює базовий клас націнкою та доступом до лаунж-зони.
 */
public class VipTicketItem extends CinemaItem {
    private static final double VIP_SURCHARGE_RATE = 0.35;
    private final boolean loungeAccess;

    public VipTicketItem(String title, double basePrice, boolean loungeAccess) {
        super(title, basePrice);
        this.loungeAccess = loungeAccess;
    }

    public boolean hasLoungeAccess() {
        return loungeAccess;
    }

    @Override
    public double calculatePrice() {
        return basePrice * (1.0 + VIP_SURCHARGE_RATE);
    }

    @Override
    public String getSummary() {
        return super.getSummary()
                + ", VIP (lounge=" + loungeAccess + ")"
                + ", total=" + calculatePrice();
    }
}