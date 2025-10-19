package flight;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class FlightSearch {
	private String departureDate;
	private String departureAirportCode;
	private boolean emergencyRowSeating;
	private String returnDate;
	private String destinationAirportCode;
	private String seatingClass;
	private int adultPassengerCount;
	private int childPassengerCount;
	private int infantPassengerCount;

	public boolean runFlightSearch(String departureDate, String departureAirportCode, boolean emergencyRowSeating,
			String returnDate, String destinationAirportCode, String seatingClass, int adultPassengerCount,
			int childPassengerCount, int infantPassengerCount) {

		//Condition 1
		int totalPassengers = adultPassengerCount + childPassengerCount + infantPassengerCount;
		if (totalPassengers < 1 || totalPassengers > 9)
			return false;

		// Condition 9
		List<String> validClasses = Arrays.asList("economy", "premium economy", "business", "first");
		if (!validClasses.contains(seatingClass))
			return false;

		// Condition 10
		if (emergencyRowSeating && !seatingClass.equals("economy"))
			return false;

		// Condition 2
		if ((emergencyRowSeating || seatingClass.equals("first")) && childPassengerCount > 0)
			return false;

		// Condition 3
		if ((emergencyRowSeating || seatingClass.equals("business")) && infantPassengerCount > 0)
			return false;

		// Condition 4
		if (childPassengerCount > adultPassengerCount * 2)
			return false;

		// Condition 5
		if (infantPassengerCount > adultPassengerCount)
			return false;

		// Condition 11
		List<String> validAirports = Arrays.asList("syd", "mel", "lax", "cdg", "del", "pvg", "doh");
		if (!validAirports.contains(departureAirportCode) || !validAirports.contains(destinationAirportCode))
			return false;
		if (departureAirportCode.equals(destinationAirportCode))
			return false;

		// Condition 7
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		sdf.setLenient(false);
		Date depDate, retDate;
		try {
			depDate = sdf.parse(departureDate);
			retDate = sdf.parse(returnDate);
		} catch (ParseException e) {
			return false; // invalid format or impossible date
		}

		// Condition 6
		Date today = resetTime(new Date());
		if (depDate.before(today))
			return false;

		// Condition 8
		if (retDate.before(depDate))
			return false;
		
		this.departureDate = departureDate;
		this.departureAirportCode = departureAirportCode;
		this.emergencyRowSeating = emergencyRowSeating;
		this.returnDate = returnDate;
		this.destinationAirportCode = destinationAirportCode;
		this.seatingClass = seatingClass;
		this.adultPassengerCount = adultPassengerCount;
		this.childPassengerCount = childPassengerCount;
		this.infantPassengerCount = infantPassengerCount;

		return true;
	}

	private Date resetTime(Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);
		return cal.getTime();
	}
	
	public String getDepartureDate() { return departureDate; }
	public String getDepartureAirportCode() { return departureAirportCode; }
	public boolean isEmergencyRowSeating() { return emergencyRowSeating; }
	public String getReturnDate() { return returnDate; }
	public String getDestinationAirportCode() { return destinationAirportCode; }
	public String getSeatingClass() { return seatingClass; }
	public int getAdultPassengerCount() { return adultPassengerCount; }
	public int getChildPassengerCount() { return childPassengerCount; }
	public int getInfantPassengerCount() { return infantPassengerCount; }
}
