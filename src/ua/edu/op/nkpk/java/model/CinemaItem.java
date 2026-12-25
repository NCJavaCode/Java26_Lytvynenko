package ua.edu.op.nkpk.java.model;

import java.util.Objects;

/**
 * Абстрактний базовий клас для сутностей кінотеатру.
 * Об'єднує спільні властивості та поведінку для подальшого спадкування.
 */
public abstract class CinemaItem {
    public static final String DOMAIN = "Cinema";

    protected String title;
    protected double basePrice;

    protected CinemaItem() {
    }

    protected CinemaItem(String title, double basePrice) {
        setTitle(title);
        setBasePrice(basePrice);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
        this.title = title.trim();
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (Double.isNaN(basePrice) || Double.isInfinite(basePrice) || basePrice < 0) {
            throw new IllegalArgumentException("Base price must be a valid non-negative number");
        }
        this.basePrice = basePrice;
    }

    /**
     * Обчислює підсумкову вартість об'єкта залежно від його типу.
     *
     * @return підсумкова вартість
     */
    public abstract double calculatePrice();

    /**
     * Повертає короткий опис об'єкта.
     *
     * @return текстовий опис
     */
    public String getSummary() {
        return "[" + DOMAIN + "] " + title + " (base=" + basePrice + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CinemaItem that = (CinemaItem) o;
        return Double.compare(that.basePrice, basePrice) == 0 && Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, basePrice);
    }
}