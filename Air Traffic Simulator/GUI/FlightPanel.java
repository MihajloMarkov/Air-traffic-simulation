package GUI;

import java.awt.*;
import java.awt.event.*;
import java.util.Vector;
import model.Flight;

public class FlightPanel extends Panel {
    private TextField originField, destinationField, timeField, durationField;
    private TextArea listArea;
    private Button addButton;
    
    public FlightPanel() {
        setLayout(new BorderLayout(5, 5));
        add(createInputPanel(), BorderLayout.NORTH);
        add(createListArea(), BorderLayout.CENTER);
    }
    
    private Panel createInputPanel() {
        Panel inputPanel = new Panel(new GridLayout(5, 2, 2, 5));
        
        inputPanel.add(new Label("Origin:", Label.RIGHT));
        originField = new TextField();
        inputPanel.add(originField);
        
        inputPanel.add(new Label("Destination:", Label.RIGHT));
        destinationField = new TextField();
        inputPanel.add(destinationField);
        
        inputPanel.add(new Label("Time (HH:MM):", Label.RIGHT));
        timeField = new TextField();
        inputPanel.add(timeField);
        
        inputPanel.add(new Label("Duration:", Label.RIGHT));
        durationField = new TextField();
        inputPanel.add(durationField);
        
        inputPanel.add(new Label(""));
        addButton = new Button("Add Flight");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        inputPanel.add(addButton);
        
        return inputPanel;
    }
    
    private TextArea createListArea() {
        listArea = new TextArea(15, 30);
        listArea.setEditable(false);
        return listArea;
    }
    
    public void addAddButtonListener(ActionListener listener) {
        addButton.addActionListener(listener);
    }
    
    public void clearFields() {
        originField.setText("");
        destinationField.setText("");
        timeField.setText("");
        durationField.setText("");
    }
    
    public String getOrigin() { return originField.getText(); }
    public String getDestination() { return destinationField.getText(); }
    public String getTime() { return timeField.getText(); }
    public String getDuration() { return durationField.getText(); }
    
    public void updateDisplay(Vector<Flight> flights) {
        StringBuilder sb = new StringBuilder();
        sb.append("FLIGHTS:\n\n");
        for(Flight flight : flights) {
            sb.append(flight.getStartAirport().getCode()+" -> "+flight.getEndAirport().getCode()+ 
                     " at "+flight.getDepartureTime()+" duration: "+flight.getFlightDuration()+"\n");
        }
        listArea.setText(sb.toString());
    }
}