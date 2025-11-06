package GUI;

import java.awt.Frame;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

import data.DataManager;
import model.ActiveFlight;
import model.Airport;
import model.Flight;

public class SimulationController {
    private SimulationControlPanel simulationControlPanel;
    private DataManager dataManager;
    private MapPanel mapPanel;
    private MainWindow mainWindow;
    private int simulationTimeMinutes = 0;
    private Timer simulationTimer;
    private boolean isRunning = false; 
    private boolean isPaused = false;
    private Vector<ActiveFlight> activeFlights = new Vector<>();
    private Map<Airport, Integer> airportQueues = new HashMap<>();
    private final int UPDATE_INTERVAL_MS = 200; 
    private final int SIM_MINUTES_PER_UPDATE = 2; 
    
    public SimulationController(SimulationControlPanel simulationControlPanel, DataManager dataManager, 
                               MapPanel mapPanel, MainWindow mainWindow) {
        this.mapPanel = mapPanel;
        this.simulationControlPanel = simulationControlPanel;
        this.mainWindow = mainWindow;
        this.dataManager = dataManager; 
        
        simulationControlPanel.addStartButtonListener(e -> startSimulation());
        simulationControlPanel.addPauseResumeButtonListener(e -> pauseResumeSimulation());
        simulationControlPanel.addResetButtonListener(e -> resetSimulation());
    }
    
    private void pauseResumeSimulation() {
        isPaused = !isPaused;
        if (isPaused) {
            simulationControlPanel.setPauseResumeButtonText("Resume");
            mainWindow.getInactivityTimer().simulationStopped();
        } else {
            simulationControlPanel.setPauseResumeButtonText("Pause");
            mainWindow.getInactivityTimer().simulationIsRunning();
        }
    }
    
    public void startSimulation() {
        isRunning = true; 
        isPaused = false;
        simulationTimeMinutes = 0;
        simulationControlPanel.updateTimeLabel(0);
        
        airportQueues.clear();
        for (Airport airport : dataManager.getAirports()) {
            airportQueues.put(airport, 0); 
        }
        
        activeFlights.clear();
        for (Flight flight : dataManager.getFlights()) {
            activeFlights.add(new ActiveFlight(flight));
        }
        
        simulationTimer = new Timer(true);
        simulationTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (!isPaused) {
                    updateSimulation();
                }
            }
        }, 0, UPDATE_INTERVAL_MS); 
        
        simulationControlPanel.disableStartButton();
        simulationControlPanel.enablePauseResumeButton();
        simulationControlPanel.enableResetButton();
        simulationControlPanel.setPauseResumeButtonText("Pause");
        
        mainWindow.getInactivityTimer().simulationIsRunning();
    }
    
    private void updateSimulation() {
        simulationTimeMinutes += SIM_MINUTES_PER_UPDATE;
        simulationControlPanel.updateTimeLabel(simulationTimeMinutes);
        
        for (ActiveFlight activeFlight : activeFlights) {
            activeFlight.update(simulationTimeMinutes, airportQueues);
        }
        
        removeFinishedFlights();
        
        mapPanel.setActiveFlights(activeFlights);
        mapPanel.repaint();
    }
    
    private void removeFinishedFlights() {
        java.util.Iterator<ActiveFlight> iterator = activeFlights.iterator();
        while (iterator.hasNext()) {
            ActiveFlight flight = iterator.next();
            if (flight.isFinished()) {
                iterator.remove();
            }
        }
    }
    
    public void resetSimulation() {
        stopSimulation();
        simulationControlPanel.updateTimeLabel(0);
        activeFlights.clear();
        mapPanel.setActiveFlights(activeFlights);
        mapPanel.repaint();
        
        simulationControlPanel.enableStartButton();
        simulationControlPanel.disablePauseResumeButton();
        simulationControlPanel.disableResetButton();
        simulationControlPanel.setPauseResumeButtonText("Pause");
        
        mainWindow.getInactivityTimer().simulationStopped();
    }
    
    public void stopSimulation() {
        if (simulationTimer != null) {
            simulationTimer.cancel();
            simulationTimer = null;
        }
        isRunning = false; 
        isPaused = false;
    }
    
    public boolean isPaused() { return isPaused; }
    public boolean isRunning() { return isRunning; }
}