package GUI;

import java.awt.*;
import java.awt.event.*;
import data.DataManager;
import util.ActivityNotifier;
import util.InactivityTimer;

public class MainWindow extends Frame {
	private DataManager dataManager;
    private AirportPanel airportPanel;
    private FlightPanel flightPanel;
    private FilePanel filePanel;
    private MapPanel mapPanel;
    private AirportFilterPanel filterPanel;
    private SimulationControlPanel simulationControlPanel;
    
    private InactivityTimer inactivityTimer;
    
    private AirportController airportController;
    private FlightController flightController;
    private FileController fileController;
    private SimulationController simulationController;
    

	public MainWindow() {
        dataManager = new DataManager();
        populateWindow();
        setupInactivityTimer();
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
        setVisible(true);
    }
    
    private void populateWindow() {
        setTitle("Air Traffic Simulator");
        setLocation(100,100);
        setSize(1600, 800);
        
        airportPanel = new AirportPanel();
        flightPanel = new FlightPanel();
        filePanel = new FilePanel();
        mapPanel = new MapPanel(dataManager.getAirports());
        filterPanel = new AirportFilterPanel(mapPanel);
        
        airportController = new AirportController(dataManager, airportPanel, this);
        flightController = new FlightController(dataManager, flightPanel, this);
        fileController = new FileController(dataManager, filePanel, this, airportController, flightController);
        
        simulationControlPanel = new SimulationControlPanel();

        simulationController = new SimulationController(simulationControlPanel,dataManager, mapPanel, this);

        
        setLayout(new BorderLayout(10, 10));
        
        Panel leftPanel = new Panel(new BorderLayout(5, 5));
        Panel inputPanel = new Panel(new GridLayout(2, 1, 10, 10));
        inputPanel.add(airportPanel);
        inputPanel.add(flightPanel);
        
        leftPanel.add(inputPanel, BorderLayout.CENTER);
        leftPanel.add(filePanel, BorderLayout.SOUTH);
        
        Panel centerPanel = new Panel(new BorderLayout(5, 5));
        centerPanel.add(mapPanel, BorderLayout.CENTER);
        centerPanel.add(simulationControlPanel,BorderLayout.NORTH);
        
        Panel rightPanel = new Panel(new BorderLayout(5, 5));
        rightPanel.add(filterPanel, BorderLayout.CENTER);
        
        add(leftPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
        updateDisplays();
    }
    
    public void updateDisplays() {
        if (airportController != null) {
            airportController.updateDisplay();
        }
        if (mapPanel != null) {
            mapPanel.setAirports(dataManager.getAirports());
        }
        if (filterPanel != null) {
            filterPanel.setAirports(dataManager.getAirports());
        }
        
        if (flightController != null) {
            flightController.updateDisplay();
        }
        
        if (simulationController != null && simulationController.isRunning()) {
            simulationController.resetSimulation();
        }
    }
    
	private void setupInactivityTimer() {
        inactivityTimer = new InactivityTimer(this);
        addActivityListeners(this);
        
        if (mapPanel != null) {
            mapPanel.setInactivityTimer(inactivityTimer);
        }
    }
    
	private void addActivityListeners(Container container) {
	    for(Component comp : container.getComponents()) {
	        comp.addMouseListener(new MouseAdapter() {
	            @Override
	            public void mouseClicked(MouseEvent e) {
	                ActivityNotifier.notifyActivity(); 
	            }
	            
	            @Override
	            public void mousePressed(MouseEvent e) {
	                ActivityNotifier.notifyActivity(); 
	            }
	            
	            @Override
	            public void mouseReleased(MouseEvent e) {
	                ActivityNotifier.notifyActivity(); 
	            }
	        });
	        
	        comp.addKeyListener(new KeyAdapter() {
	            @Override
	            public void keyTyped(KeyEvent e) {
	                ActivityNotifier.notifyActivity(); 
	            }
	            
	            @Override
	            public void keyPressed(KeyEvent e) {
	                ActivityNotifier.notifyActivity(); 
	            }
	            
	            @Override
	            public void keyReleased(KeyEvent e) {
	                ActivityNotifier.notifyActivity(); 
	            }
	        });
	        
	        if (comp instanceof Container) {
	            addActivityListeners((Container) comp);
	        }
	    }
	}
    
	@Override
    public void dispose() {
        if (inactivityTimer != null) {
            inactivityTimer.stop();
        }
        if (mapPanel != null) {
            mapPanel.stopBlinking();
        }
        if (simulationController != null) {
            simulationController.stopSimulation();
        }
        super.dispose();
    }
    
    public AirportFilterPanel getFilterPanel() {
        return filterPanel;
    }
    
    public InactivityTimer getInactivityTimer() {
		return inactivityTimer;
	}
}