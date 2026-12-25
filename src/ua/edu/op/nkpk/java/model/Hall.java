package ua.edu.op.nkpk.java.model;

import java.util.Objects;

/**
 * Клас Hall імітує сутність "Кінозал" у кінотеатрі.
 * Містить інформацію про назву, місткість залу та кількість рядів.
 *
 * @author Yelyzaveta Lytvynenko
 * @version 1.4
 */
public class Hall implements Cloneable, Nameble, Priceable {
    private String className = "Hall";
    private String name;
    private int capacity;
    private int rows;

    public Hall() {
    }

    public Hall(String name, int capacity) {
        setName(name);
        setCapacity(capacity);
    }

    public Hall(String name, int capacity, int rows) {
        setName(name);
        setCapacity(capacity);
        setRows(rows);
    }

    public Hall(Hall other) {
        if (other == null) {
            throw new IllegalArgumentException("Hall cannot be null");
        }
        setName(other.name);
        setCapacity(other.capacity);
        setRows(other.rows);
    }

    @Override
    public String getClassName() {
        return className;
    }

    @Override
    public double getDisplayPrice() {
        return capacity * 100.0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Hall name cannot be null or blank");
        }
        this.name = name.trim();
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }
        this.capacity = capacity;
    }

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        if (rows < 0) {
            throw new IllegalArgumentException("Rows cannot be negative");
        }
        this.rows = rows;
    }

    @Override
    public Hall clone() {
        try {
            Hall copy = (Hall) super.clone();
            copy.className = this.className;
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