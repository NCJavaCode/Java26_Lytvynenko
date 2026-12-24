package ua.edu.op.nkpk.java.model;

import java.util.Objects;

/**
 * Клас Hall імітує сутність "Кінозал" у кінотеатрі.
 * Містить інформацію про назву, місткість залу та кількість рядів.
 *
 * @author Yelyzaveta Lytvynenko
 * @version 1.1
 */
public class Hall implements Cloneable {
    private String name;
    private int capacity;
    private int rows;

    /**
     * Конструктор за замовчуванням.
     */
    public Hall() {
    }

    /**
     * Конструктор з параметрами для ініціалізації залу (назва та місткість).
     *
     * @param name назва залу
     * @param capacity місткість залу
     */
    public Hall(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    /**
     * Конструктор з параметрами для ініціалізації залу (назва, місткість та кількість рядів).
     *
     * @param name назва залу
     * @param capacity місткість залу
     * @param rows кількість рядів у залі
     */
    public Hall(String name, int capacity, int rows) {
        this.name = name;
        this.capacity = capacity;
        this.rows = rows;
    }

    /**
     * Конструктор копіювання для створення нового об'єкта Hall на основі наявного.
     *
     * @param other вихідний об'єкт Hall для копіювання
     */
    public Hall(Hall other) {
        if (other == null) {
            throw new IllegalArgumentException("Hall cannot be null");
        }
        this.name = other.name;
        this.capacity = other.capacity;
        this.rows = other.rows;
    }

    /**
     * Повертає назву залу.
     *
     * @return назва залу
     */
    public String getName() {
        return name;
    }

    /**
     * Встановлює назву залу.
     *
     * @param name нова назва залу
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Повертає місткість залу.
     *
     * @return місткість залу
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Встановлює місткість залу.
     *
     * @param capacity нова місткість залу
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Повертає кількість рядів у залі.
     *
     * @return кількість рядів
     */
    public int getRows() {
        return rows;
    }

    /**
     * Встановлює кількість рядів у залі.
     *
     * @param rows нова кількість рядів
     */
    public void setRows(int rows) {
        this.rows = rows;
    }

    /**
     * Створює та повертає копію цього об'єкта Hall.
     *
     * @return копія об'єкта Hall
     */
    @Override
    public Hall clone() {
        try {
            Hall copy = (Hall) super.clone();
            copy.name = this.name;
            copy.capacity = this.capacity;
            copy.rows = this.rows;
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Hall hall = (Hall) o;
        if (capacity != hall.capacity) return false;
        if (rows != hall.rows) return false;
        return Objects.equals(name, hall.name);
    }

    @Override
    public int hashCode() {
        int result = Integer.hashCode(capacity);
        result = 31 * result + Integer.hashCode(rows);
        result = 31 * result + (name != null ? name.hashCode() : 0);
        return result;
    }
}