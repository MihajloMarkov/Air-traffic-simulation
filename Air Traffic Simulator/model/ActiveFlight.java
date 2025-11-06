package model;

import java.awt.Point;
import java.util.Map;
import util.CoordinateConverter;

public class ActiveFlight {
    private Flight flight;
    private double progress; 
    private boolean isFlying;
    private int takeoffTime; 
    private boolean isQueued;
    
    public ActiveFlight(Flight flight) {
        this.flight = flight;
        this.progress = 0.0;
        this.isFlying = false;
        this.isQueued = false;
    }
    
    public void update(int currentTime, Map<Airport, Integer> airportQueues) {
        if (!isFlying && !isQueued) {
            int departureTime = flight.getDepartureTime().getHour() * 60 + 
                               flight.getDepartureTime().getMinute();
            
            if (currentTime >= departureTime) {
                isQueued = true;
                Airport airport = flight.getStartAirport();
                
                int nextAvailableTime = airportQueues.getOrDefault(airport, 0);
                
                if (currentTime >= nextAvailableTime) {
                    takeOff(currentTime);
                    airportQueues.put(airport, currentTime + 10);
                }
            }
        } else if (isQueued && !isFlying) {
            Airport airport = flight.getStartAirport();
            int nextAvailableTime = airportQueues.getOrDefault(airport, 0);
            
            if (currentTime >= nextAvailableTime) {
                takeOff(currentTime);
                airportQueues.put(airport, currentTime + 10);
            }
        }
        
        if (isFlying) {
            int elapsed = currentTime - takeoffTime;
            progress = (double) elapsed / flight.getFlightDuration();
            if (progress > 1.0) progress = 1.0;
        }
    }
    
    public void takeOff(int currentTime) {
        isFlying = true;
        isQueued = false;
        takeoffTime = currentTime;
    }
    
    public Point getCurrentPosition(CoordinateConverter converter) {
        if (!isFlying) return null;
        
        Airport start = flight.getStartAirport();
        Airport end = flight.getEndAirport();
        
        double currentX = start.getX() + progress * (end.getX() - start.getX());
        double currentY = start.getY() + progress * (end.getY() - start.getY());
        
        return converter.convertToScreen(currentX, currentY);
    }
    
    @Override
    public String toString() {
        return flight.getStartAirport().getCode() + "->" + flight.getEndAirport().getCode() + 
               " (Flying: " + isFlying + ", Progress: " + progress + ")";
    }
    
    public boolean isFlying() { return isFlying; }
    public boolean isFinished() { return progress >= 1.0; }
    public boolean isQueued() { return isQueued; }
    public Flight getFlight() { return flight; }
    public int getTakeoffTime() { return takeoffTime; }
}