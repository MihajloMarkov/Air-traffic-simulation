package GUI;

import java.awt.*;
import java.awt.event.*;

public class FilePanel extends Panel {
    private TextField loadAirportsField, loadFlightsField, saveAirportsField, saveFlightsField;
    private Button loadAirportsBtn, loadFlightsBtn, saveAirportsBtn, saveFlightsBtn;
    
    public FilePanel() {
        setLayout(new GridLayout(4, 3, 5, 5));
        
        add(new Label("Load Airports:"));
        loadAirportsField = new TextField();
        add(loadAirportsField);
        loadAirportsBtn = new Button("Load");
        loadAirportsBtn.setFont(new Font("Arial", Font.BOLD, 12));
        add(loadAirportsBtn);
        
        add(new Label("Load Flights:"));
        loadFlightsField = new TextField();
        add(loadFlightsField);
        loadFlightsBtn = new Button("Load");
        loadFlightsBtn.setFont(new Font("Arial", Font.BOLD, 12));
        add(loadFlightsBtn);
        
        add(new Label("Save Airports:"));
        saveAirportsField = new TextField();
        add(saveAirportsField);
        saveAirportsBtn = new Button("Save");
        saveAirportsBtn.setFont(new Font("Arial", Font.BOLD, 12));
        add(saveAirportsBtn);
        
        add(new Label("Save Flights:"));
        saveFlightsField = new TextField();
        add(saveFlightsField);
        saveFlightsBtn = new Button("Save");
        saveFlightsBtn.setFont(new Font("Arial", Font.BOLD, 12));
        add(saveFlightsBtn);
    }
    
    public void addLoadAirportsListener(ActionListener listener) {
        loadAirportsBtn.addActionListener(listener);
    }
    
    public void addLoadFlightsListener(ActionListener listener) {
        loadFlightsBtn.addActionListener(listener);
    }
    
    public void addSaveAirportsListener(ActionListener listener) {
        saveAirportsBtn.addActionListener(listener);
    }
    
    public void addSaveFlightsListener(ActionListener listener) {
        saveFlightsBtn.addActionListener(listener);
    }
    
    public String getLoadAirportsFilename() { return loadAirportsField.getText(); }
    public String getLoadFlightsFilename() { return loadFlightsField.getText(); }
    public String getSaveAirportsFilename() { return saveAirportsField.getText(); }
    public String getSaveFlightsFilename() { return saveFlightsField.getText(); }
}