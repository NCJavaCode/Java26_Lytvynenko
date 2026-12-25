package ua.edu.op.nkpk.java.model;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.*;

public class HallTest {

    @BeforeClass
    public static void setUpClass() {
        System.out.println("Початок тестування HallTest");
    }

    @AfterClass
    public static void tearDownClass() {
        System.out.println("Завершення тестування HallTest");
    }

    @Test
    public void testCloneCreatesDistinctEqualCopy() {
        Hall original = new Hall("Red Hall", 120, 10);
        Hall copy = original.clone();

        assertNotNull(copy);
        assertNotSame(original, copy);
        assertEquals(original, copy);
    }

    @Test
    public void testEqualsWithDifferentObject() {
        Hall hall = new Hall("Blue Hall", 80, 8);
        assertNotEquals(hall, "not a hall");
        assertNotEquals(hall, null);
    }
}