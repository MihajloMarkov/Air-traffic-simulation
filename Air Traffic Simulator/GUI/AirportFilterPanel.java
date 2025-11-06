package GUI;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.ScrollPane;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Vector;


import model.Airport;
import util.ActivityNotifier;

public class AirportFilterPanel extends Panel
{
	private Vector<Airport> airports;
    private Map<Airport, Checkbox> airportCheckboxes;
    private MapPanel mapPanel;
    private Panel checkboxesPanel;
    private ScrollPane scrollPane;
    
    public AirportFilterPanel(MapPanel mapPanel) {
        this.mapPanel = mapPanel;
        this.airports = new Vector<>();
        this.airportCheckboxes = new HashMap<>();
        
        setLayout(new BorderLayout(5, 5));
        setPreferredSize(new Dimension(250, 400));
        
        Label titleLabel = new Label("Airport Visibility Filter", Label.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel, BorderLayout.NORTH);
        
        checkboxesPanel = new Panel();
        checkboxesPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 3));
        
        scrollPane = new ScrollPane();
        scrollPane.add(checkboxesPanel);
        add(scrollPane, BorderLayout.CENTER);
        
        Panel buttonPanel = new Panel(new FlowLayout());
        
        Button selectAllButton = new Button("Select All");
        selectAllButton.addActionListener(e -> {
            setAllCheckboxes(true);
            ActivityNotifier.notifyActivity();
        });
        
        Button deselectAllButton = new Button("Deselect All");
        deselectAllButton.addActionListener(e -> {
            setAllCheckboxes(false);
            ActivityNotifier.notifyActivity();
        });
        
        buttonPanel.add(selectAllButton);
        buttonPanel.add(deselectAllButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    

	public void setAirports(Vector<Airport> airports) {
        this.airports = airports;
        updateCheckboxes();
    }

	 private void updateCheckboxes() {
	        checkboxesPanel.removeAll();
	        airportCheckboxes.clear();
	        
	        Panel containerPanel = new Panel(new GridLayout(0, 1, 2, 2));
	        
	        for (Airport airport : airports) {
	            Checkbox checkbox = new Checkbox(airport.getCode() + " - " + airport.getName(), true);
	            checkbox.setFont(new Font("Arial", Font.PLAIN, 11));
	            
	            checkbox.setPreferredSize(new Dimension(220, 20));
	            
	            checkbox.addItemListener(e -> {
	                updateMapDisplay();
	                ActivityNotifier.notifyActivity();
	            });
	            
	            containerPanel.add(checkbox);
	            airportCheckboxes.put(airport, checkbox);
	        }
	        
	        checkboxesPanel.add(containerPanel);
	        
	        checkboxesPanel.validate();
	        checkboxesPanel.repaint();
	        validate();
	        repaint();
	    }
	
	private void setAllCheckboxes(boolean state) 
	{
		for(Checkbox checkbox : airportCheckboxes.values())
		{
			checkbox.setState(state);
		}
        updateMapDisplay();
	}


	private void updateMapDisplay() {
		Vector<Airport> selectedAirports=new Vector<Airport>();
		for (Map.Entry<Airport, Checkbox> entry : airportCheckboxes.entrySet()) {
            if (entry.getValue().getState()) {
                selectedAirports.add(entry.getKey());
            }
        }
        
        if (mapPanel != null) {
            mapPanel.setAirports(selectedAirports);
        }
	}
	
	public Vector<Airport> getVisibleAirports() {
        Vector<Airport> visibleAirports = new Vector<>();
        
        for (Map.Entry<Airport, Checkbox> entry : airportCheckboxes.entrySet()) {
            if (entry.getValue().getState()) {
                visibleAirports.add(entry.getKey());
            }
        }
        
        return visibleAirports;
    }
}
