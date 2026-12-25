package ua.edu.op.nkpk.java.model;

/**
 * Клас Ticket імітує сутність "Квиток" на сеанс у кінотеатрі.
 * Містить інформацію про фільм, місце та ціну квитка.
 *
 * @author Yelyzaveta Lytvynenko
 * @version 1.1
 */
public class Ticket {
    private Movie movie;
    private int seat;
    private double price;

    /**
     * Конструктор за замовчуванням для створення квитка.
     */
    public Ticket() {
    }

    /**
     * Створює новий квиток із заданими параметрами фільму, місця та ціни.
     *
     * @param movie фільм, на який купується квиток
     * @param seat номер місця
     * @param price вартість квитка
     */
    public Ticket(Movie movie, int seat, double price) {
        setMovie(movie);
        setSeat(seat);
        setPrice(price);
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        if (movie == null) {
            throw new IllegalArgumentException("Movie cannot be null");
        }
        this.movie = movie;
    }

    public int getSeat() {
        return seat;
    }

    public void setSeat(int seat) {
        if (seat <= 0) {
            throw new IllegalArgumentException("Seat number must be positive");
        }
        this.seat = seat;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (Double.isNaN(price) || Double.isInfinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be a valid non-negative number");
        }
        this.price = price;
    }
}