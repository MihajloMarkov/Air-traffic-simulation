package GUI;

import data.DataManager;
import java.awt.Frame;
import java.io.IOException;

public class FileController {
    private DataManager dataManager;
    private FilePanel filePanel;
    private Frame parentFrame;
    private AirportController airportController;
    private FlightController flightController;
    
    public FileController(DataManager dataManager, FilePanel filePanel, Frame parentFrame,
                         AirportController airportController, FlightController flightController) {
        this.dataManager = dataManager;
        this.filePanel = filePanel;
        this.parentFrame = parentFrame;
        this.airportController = airportController;
        this.flightController = flightController;
        setupListeners();
    }
    
    private void setupListeners() {
        filePanel.addLoadAirportsListener(e -> loadAirports());
        filePanel.addLoadFlightsListener(e -> loadFlights());
        filePanel.addSaveAirportsListener(e -> saveAirports());
        filePanel.addSaveFlightsListener(e -> saveFlights());
    }
    
    public void loadAirports() {
        try {
            String filename = filePanel.getLoadAirportsFilename();
            if (filename.isEmpty()) {
                DialogHelper.showError(parentFrame, "Please enter a filename to load airports.");
                return;
            }
            
            dataManager.clearAirports();
            dataManager.importAirportsFromCSV(filename);
            if (!dataManager.validFlights()) {
                dataManager.clearFlights();
            }
            airportController.updateDisplay();
            flightController.updateDisplay();
            DialogHelper.showInfo(parentFrame, "Airports loaded successfully from " + filename);
            if (parentFrame instanceof MainWindow) {
                ((MainWindow) parentFrame).updateDisplays();
            }
            
        } catch (IOException e) {
            DialogHelper.showError(parentFrame, "Error loading airports: " + e.getMessage());
        }
    }
    
    public void loadFlights() {
        try {
            String filename = filePanel.getLoadFlightsFilename();
            if (filename.isEmpty()) {
                DialogHelper.showError(parentFrame, "Please enter a filename to load flights.");
                return;
            }
            
            dataManager.clearFlights();
            dataManager.importFlightsFromCSV(filename);
            flightController.updateDisplay();
            DialogHelper.showInfo(parentFrame, "Flights loaded successfully from " + filename);
            
        } catch (IOException e) {
            DialogHelper.showError(parentFrame, "Error loading flights: " + e.getMessage());
        }
    }
    
    public void saveAirports() {
        try {
            String filename = filePanel.getSaveAirportsFilename();
            if (filename.isEmpty()) {
                DialogHelper.showError(parentFrame, "Please enter a filename to save airports.");
                return;
            }
            
            dataManager.exportAirportsToCSV(filename);
            DialogHelper.showInfo(parentFrame, "Airports saved successfully to " + filename);
            
        } catch (IOException e) {
            DialogHelper.showError(parentFrame, "Error saving airports: " + e.getMessage());
        }
    }
    
    public void saveFlights() {
        try {
            String filename = filePanel.getSaveFlightsFilename();
            if (filename.isEmpty()) {
                DialogHelper.showError(parentFrame, "Please enter a filename to save flights.");
                return;
            }
            
            dataManager.exportFlightsToCSV(filename);
            DialogHelper.showInfo(parentFrame, "Flights saved successfully to " + filename);
            
        } catch (IOException e) {
            DialogHelper.showError(parentFrame, "Error saving flights: " + e.getMessage());
        }
    }
}