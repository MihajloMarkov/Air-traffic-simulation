package GUI;

import java.awt.*;
import java.awt.event.*;
import java.util.Vector;
import model.Airport;

public class AirportPanel extends Panel {
    private TextField nameField, codeField, xField, yField;
    private TextArea listArea;
    private Button addButton;
    
    public AirportPanel() {
        setLayout(new BorderLayout(5, 5));
        add(createInputPanel(), BorderLayout.NORTH);
        add(createListArea(), BorderLayout.CENTER);
    }
    
    private Panel createInputPanel() {
        Panel inputPanel = new Panel(new GridLayout(5, 2, 2, 5));
        
        inputPanel.add(new Label("Name:", Label.RIGHT));
        nameField = new TextField();
        inputPanel.add(nameField);
        
        inputPanel.add(new Label("Code:", Label.RIGHT));
        codeField = new TextField();
        inputPanel.add(codeField);
        
        inputPanel.add(new Label("X:", Label.RIGHT));
        xField = new TextField();
        inputPanel.add(xField);
        
        inputPanel.add(new Label("Y:", Label.RIGHT));
        yField = new TextField();
        inputPanel.add(yField);
        
        inputPanel.add(new Label(""));
        addButton = new Button("Add Airport");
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
        nameField.setText("");
        codeField.setText("");
        xField.setText("");
        yField.setText("");
    }
    
    public String getName() { return nameField.getText(); }
    public String getCode() { return codeField.getText(); }
    public String getXValue() { return xField.getText(); }
    public String getYValue() { return yField.getText(); }
    
    public void updateDisplay(Vector<Airport> airports) {
        StringBuilder sb = new StringBuilder();
        sb.append("AIRPORTS:\n\n");
        for(Airport airport : airports) {
            sb.append(airport.getName()+", "+airport.getCode()+" at: ("+airport.getX()+", "+airport.getY()+")\n");
        }
        listArea.setText(sb.toString());
    }
}