package model;

import java.time.LocalTime;

public class Flight {
	private Airport startAirport;
	private Airport endAirport;
	private LocalTime departureTime;
	private int flightDuration;
	
	
	public Flight(Airport startAirport, Airport endAirport, LocalTime departureTime, int flightDuration) 
	{
		if (startAirport == null || endAirport == null) {throw new IllegalArgumentException("Airports cannot be null");}
        if (flightDuration <= 0) {throw new IllegalArgumentException("Duration must be positive");}
		this.startAirport = startAirport;
		this.endAirport = endAirport;
		this.departureTime = departureTime;
		this.flightDuration = flightDuration;
	}
	
	public LocalTime endTime(){
		return departureTime.plusMinutes(flightDuration);
	}

	public Airport getStartAirport() {
		return startAirport;
	}

	 public void setStartAirport(Airport startAirport) {
	        if (startAirport == null) {
	            throw new IllegalArgumentException("Start airport cannot be null");
	        }
	        this.startAirport = startAirport;
	    }

	public Airport getEndAirport() {
		return endAirport;
	}

	public void setEndAirport(Airport endAirport) {
        if (endAirport == null) {
            throw new IllegalArgumentException("End airport cannot be null");
        }
        this.endAirport = endAirport;
    }

	public LocalTime getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(LocalTime departureTime) {
		this.departureTime = departureTime;
	}

	public int getFlightDuration() {
		return flightDuration;
	}

	public void setFlightDuration(int flightDuration) {
        if (flightDuration <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.flightDuration = flightDuration;
    }
	
	
}
