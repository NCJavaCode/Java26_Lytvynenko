package ua.edu.op.nkpk.java.model;

/**
 * Клас Movie імітує поведінку сутності "Фільм" у кінотеатрі.
 * Містить інформацію про назву, тривалість та жанр фільму.
 *
 * @author Yelyzaveta Lytvynenko
 * @version 1.3
 */
public class Movie implements Nameble, Priceable {
    private String className = "Movie";
    private String title;
    private int durationMinutes;
    private String genre;

    /**
     * Конструктор за замовчуванням для створення порожнього об'єкта фільму.
     */
    public Movie() {
    }

    /**
     * Створення об'єкта Фільм із заданими параметрами.
     *
     * @param title назва фільму
     * @param durationMinutes тривалість фільму у хвилинах
     * @param genre жанр фільму
     */
    public Movie(String title, int durationMinutes, String genre) {
        setTitle(title);
        setDurationMinutes(durationMinutes);
        setGenre(genre);
    }

    @Override
    public String getClassName() {
        return className;
    }

    @Override
    public double getDisplayPrice() {
        return durationMinutes * 1.5;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie title cannot be null or blank");
        }
        this.title = title.trim();
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes < 0) {
            throw new IllegalArgumentException("Duration cannot be negative");
        }
        this.durationMinutes = durationMinutes;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie genre cannot be null or blank");
        }
        this.genre = genre.trim();
    }
}