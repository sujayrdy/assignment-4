package flight;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


 //  Unit tests for FlightSearch using JUnit 5.
 // Each test corresponds to a condition from the assignment.
public class FlightSearchTest {

    private FlightSearch fs;

    @BeforeEach
    public void setUp() {
        fs = new FlightSearch();
    }

    // 1. Passenger count test (boundary)
    @Test
    public void testPassengerCountInvalid() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 0, 0, 0));
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 9, 1, 0));
    }

    // 2. Children not allowed in emergency row or first class
    @Test
    public void testChildrenInEmergencyOrFirstClass() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", true, "25/12/2025", "mel", "economy", 1, 1, 0));
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "first", 1, 1, 0));
    }

    // 3. Infants not allowed in emergency row or business class
    @Test
    public void testInfantsInInvalidSeats() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", true, "25/12/2025", "mel", "economy", 1, 0, 1));
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "business", 1, 0, 1));
    }

    // 4. Each adult can accompany up to 2 children
    @Test
    public void testTooManyChildrenForAdults() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 1, 3, 0));
    }

    // 5. One infant per adult
    @Test
    public void testTooManyInfantsForAdults() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 1, 0, 2));
    }

    // 6. Departure date cannot be in past
    @Test
    public void testPastDepartureDate() {
        assertFalse(fs.runFlightSearch("10/01/2023", "syd", false, "20/01/2023", "mel", "economy", 1, 0, 0));
    }

    // 7. Invalid date format / impossible date
    @Test
    public void testInvalidDateFormat() {
        assertFalse(fs.runFlightSearch("29/02/2026", "syd", false, "05/03/2026", "mel", "economy", 1, 0, 0));
        assertFalse(fs.runFlightSearch("31/11/2025", "syd", false, "05/12/2025", "mel", "economy", 1, 0, 0));
    }

    // 8. Return date before departure date
    @Test
    public void testReturnBeforeDeparture() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "15/12/2025", "mel", "economy", 1, 0, 0));
    }

    // 9. Invalid seating class
    @Test
    public void testInvalidSeatingClass() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "luxury", 1, 0, 0));
    }

    // 10. Emergency row only for economy
    @Test
    public void testEmergencyRowInvalidClass() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", true, "25/12/2025", "mel", "first", 1, 0, 0));
    }

    // 11. Invalid airports or same airport
    @Test
    public void testInvalidAirports() {
        assertFalse(fs.runFlightSearch("20/12/2025", "xyz", false, "25/12/2025", "mel", "economy", 1, 0, 0));
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "syd", "economy", 1, 0, 0));
    }

    // 12. All valid input (test multiple combinations)
    @Test
    public void testAllValidCombinations() {
        assertTrue(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 2, 2, 1));
        assertEquals("syd", fs.getDepartureAirportCode());
        assertEquals("mel", fs.getDestinationAirportCode());
        assertEquals("economy", fs.getSeatingClass());
        assertEquals(2, fs.getAdultPassengerCount());
        assertEquals(2, fs.getChildPassengerCount());
        assertEquals(1, fs.getInfantPassengerCount());

        assertTrue(fs.runFlightSearch("05/01/2026", "mel", false, "10/01/2026", "pvg", "premium economy", 1, 0, 0));
        assertTrue(fs.runFlightSearch("15/02/2026", "del", false, "25/02/2026", "cdg", "first", 1, 0, 0));
        assertTrue(fs.runFlightSearch("10/03/2026", "lax", false, "20/03/2026", "doh", "business", 2, 0, 0));
    }
}
