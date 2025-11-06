package GUI;

import data.DataManager;
import model.Airport;
import model.Flight;
import java.awt.Frame;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class FlightController {
    private DataManager dataManager;
    private FlightPanel flightPanel;
    private Frame parentFrame;
    
    public FlightController(DataManager dataManager, FlightPanel flightPanel, Frame parentFrame) {
        this.dataManager = dataManager;
        this.flightPanel = flightPanel;
        this.parentFrame = parentFrame;
        setupListeners();
    }
    
    private void setupListeners() {
        flightPanel.addAddButtonListener(e -> addFlight());
    }
    
    public void addFlight() {
        try {
            String startCode = flightPanel.getOrigin();
            String endCode = flightPanel.getDestination();
            LocalTime departureTime = LocalTime.parse(flightPanel.getTime());
            int duration = Integer.parseInt(flightPanel.getDuration());
            
            Airport startAirport = dataManager.findAirportByCode(startCode);
            Airport endAirport = dataManager.findAirportByCode(endCode);
            
            if (startAirport == null) {
                DialogHelper.showError(parentFrame, "Start airport code not found: " + startCode);
                return;
            }
            
            if (endAirport == null) {
                DialogHelper.showError(parentFrame, "End airport code not found: " + endCode);
                return;
            }
            
            if (startAirport.equals(endAirport)) {
                DialogHelper.showError(parentFrame, "Start and end airports must be different");
                return;
            }
            
            Flight flight = new Flight(startAirport, endAirport, departureTime, duration);
            dataManager.addFlight(flight);
            
            flightPanel.clearFields();
            updateDisplay();
            
            if (parentFrame instanceof MainWindow) {
                ((MainWindow) parentFrame).updateDisplays();
            }
            
        } catch (DateTimeParseException e) {
            DialogHelper.showError(parentFrame, "Invalid time format. Please use HH:MM format.");
        } catch (NumberFormatException e) {
            DialogHelper.showError(parentFrame, "Invalid number format. Please enter a valid duration.");
        } catch (IllegalArgumentException e) {
            DialogHelper.showError(parentFrame, e.getMessage());
        }
    }
    
    public void updateDisplay() {
        flightPanel.updateDisplay(dataManager.getFlights());
    }
}