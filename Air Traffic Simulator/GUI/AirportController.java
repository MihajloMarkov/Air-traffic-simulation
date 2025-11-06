package GUI;

import data.DataManager;
import model.Airport;
import java.awt.Frame;

public class AirportController {
    private DataManager dataManager;
    private AirportPanel airportPanel;
    private Frame parentFrame;
    
    public AirportController(DataManager dataManager, AirportPanel airportPanel, Frame parentFrame) {
        this.dataManager = dataManager;
        this.airportPanel = airportPanel;
        this.parentFrame = parentFrame;
        setupListeners();
    }
    
    private void setupListeners() {
        airportPanel.addAddButtonListener(e -> addAirport());
    }
    
    public void addAirport() {
        try {
            String name = airportPanel.getName();
            String code = airportPanel.getCode();
            double x = Double.parseDouble(airportPanel.getXValue());
            double y = Double.parseDouble(airportPanel.getYValue());
            
            dataManager.addAirport(new Airport(name, code, x, y));
            airportPanel.clearFields();
            updateDisplay();
            if (parentFrame instanceof MainWindow) {
                ((MainWindow) parentFrame).updateDisplays();
            }
            
        } catch (NumberFormatException e) {
            DialogHelper.showError(parentFrame, "Invalid number format. Please enter valid coordinates.");
        } catch (IllegalArgumentException e) {
            DialogHelper.showError(parentFrame, e.getMessage());
        }
    }
    
    public void updateDisplay() {
        airportPanel.updateDisplay(dataManager.getAirports());
    }
}