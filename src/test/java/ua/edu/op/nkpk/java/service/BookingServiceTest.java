package ua.edu.op.nkpk.java.service;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import ua.edu.op.nkpk.java.model.Movie;
import ua.edu.op.nkpk.java.model.Ticket;

import static org.junit.Assert.*;

public class BookingServiceTest {

    @BeforeClass
    public static void setUpClass() {
        System.out.println("Початок тестування BookingServiceTest");
    }

    @AfterClass
    public static void tearDownClass() {
        System.out.println("Завершення тестування BookingServiceTest");
    }

    @Test
    public void testGetBookedTicketOutOfBoundsReturnsNull() {
        BookingService service = new BookingService();
        Ticket result = service.getBookedTicket(999);
        assertNull(result);
    }

    @Test
    public void testDescribeMovieNullReturnsNull() {
        BookingService service = new BookingService();
        String result = service.describeMovie(null);
        assertNull(result);
    }

    @Test
    public void testDescribeMovieValidReturnsNonNullString() {
        BookingService service = new BookingService();
        Movie movie = new Movie();
        String result = service.describeMovie(movie);
        assertNotNull(result);
    }
}