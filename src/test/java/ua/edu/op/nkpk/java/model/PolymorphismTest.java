package ua.edu.op.nkpk.java.model;

import org.junit.Test;
import ua.edu.op.nkpk.java.service.BookingService;

import static org.junit.Assert.*;

public class PolymorphismTest {

    @Test
    public void testDynamicPolymorphismWithCinemaItemHierarchy() {
        CinemaItem[] items = new CinemaItem[] {
                new StandardTicketItem("Dune", 200.0, 12),
                new VipTicketItem("Interstellar", 200.0, true)
        };

        // Виклик перевизначених методів через посилання базового типу CinemaItem
        assertEquals(200.0, items[0].calculatePrice(), 0.001);
        assertEquals(270.0, items[1].calculatePrice(), 0.001);

        assertTrue(items[0].getSummary().contains("seat=12"));
        assertTrue(items[1].getSummary().contains("VIP (lounge=true)"));
    }

    @Test
    public void testStaticPolymorphismInBookingService() {
        BookingService service = new BookingService();

        // Виклик перевантажених методів calculatePrice(...)
        assertEquals(220.0, service.calculatePrice(200.0), 0.001);
        assertEquals(200.0, service.calculatePrice(200.0, 10.0), 0.001);
        assertEquals(180.0, service.calculatePrice(200.0, 3), 0.001);
    }
}