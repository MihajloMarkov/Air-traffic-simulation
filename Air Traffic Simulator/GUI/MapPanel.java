package GUI;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Panel;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

import model.ActiveFlight;
import model.Airport;
import util.CoordinateConverter;
import util.InactivityTimer;

public class MapPanel extends Panel {
    private Vector<Airport> airports;
    private Airport selectedAirport;
    private CoordinateConverter coordinateConverter;
    private Timer blinkTimer;
    private boolean blinkState;
    private InactivityTimer inactivityTimer;
    private Vector<ActiveFlight> activeFlights;
    
    private final int airportSize = 10; 
    private final int BLINK_INTERVAL = 500; 
    private final Color AIRPORT_COLOR = Color.GRAY;
    private final Color SELECTED_COLOR = Color.RED;
    private final Color TEXT_COLOR = Color.BLACK;
    private final Color GRID_COLOR = new Color(220, 220, 220);
    private final Color AXIS_COLOR = Color.BLACK;
    private final int GRID_SPACING = 10;
    private final int MARGIN = 20; 
    private final Color AIRPLANE_COLOR = Color.BLUE;
    private final int AIRPLANE_SIZE = 8;

    
    public MapPanel(Vector<Airport> airports) {
        this.airports = airports;
        selectedAirport = null;
        blinkState = false;
        
        setBackground(Color.WHITE);
        setupBlinkTimer();
        setupMouseListener();
    }

    private void setupBlinkTimer() {
        blinkTimer = new Timer();
        blinkTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                blinkState = !blinkState;
                EventQueue.invokeLater(() -> repaint());
            }
        }, 0, BLINK_INTERVAL);
    }

    private void setupMouseListener() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMapClick(e.getX(), e.getY());
            }
        });
    }

    private void handleMapClick(int x, int y) {
        if (coordinateConverter == null) return;
        
        int adjustedX = x - MARGIN;
        int adjustedY = y - MARGIN;
        
        if (adjustedX < 0 || adjustedY < 0 || 
            adjustedX > coordinateConverter.getPanelWidth() || 
            adjustedY > coordinateConverter.getPanelHeight()) {
            return;
        }
        
        for (Airport airport : airports) {
            Point screenPos = coordinateConverter.convertToScreen(airport.getX(), airport.getY());
            
            double distance = Math.sqrt(Math.pow(adjustedX - screenPos.x, 2) + Math.pow(adjustedY - screenPos.y, 2));
            
            if (distance <= airportSize) {
                if (airport.equals(selectedAirport)) {
                    setSelectedAirport(null);
                    if (inactivityTimer != null) {
                        inactivityTimer.airportUnselected();
                    }
                } else {
                    setSelectedAirport(airport);
                    if (inactivityTimer != null) {
                        inactivityTimer.airportIsSelected();
                    }
                }
                break;
            }
        }
    }

    public void setSelectedAirport(Airport airport) {
        this.selectedAirport = airport;
        repaint();
    }

    public void setAirports(Vector<Airport> airports) {
        this.airports = airports;
        repaint();
    }
    
    public void setActiveFlights(Vector<ActiveFlight> activeFlights) {
        this.activeFlights = activeFlights;
        repaint();
    }
    
    public Airport getSelectedAirport() {
        return selectedAirport;
    }
    
    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, width, height);
        if (width > 0 && height > 0) {
            coordinateConverter = new CoordinateConverter(width - 2*MARGIN, height - 2*MARGIN);
        }
    }
    
    @Override
    public void paint(Graphics g) {
        super.paint(g);
        
        if (coordinateConverter == null) {
            return;
        }
        
        if (airports.isEmpty()) {
            g.setColor(Color.BLACK);
            g.drawString("No airports to display", getWidth()/2 - 50, getHeight()/2);
            return;
        }
        
        drawGrid(g);
        drawAxes(g);
        
        for (Airport airport : airports) {
            drawAirport(g, airport);
        }
        
        drawAirplanes(g);
    }

    private void drawGrid(Graphics g) {
        if (coordinateConverter == null) return;
        
        g.setColor(GRID_COLOR);
        
        for (int x = -90; x <= 90; x += GRID_SPACING) {
            Point screenPoint = coordinateConverter.convertToScreen(x, 0);
            int adjustedX = screenPoint.x + MARGIN;
            g.drawLine(adjustedX, MARGIN, adjustedX, getHeight() - MARGIN);
            
            if (x != 0) {
                g.setColor(Color.DARK_GRAY);
                g.drawString(String.valueOf(x), adjustedX - 5, getHeight() - MARGIN + 15);
                g.setColor(GRID_COLOR);
            }
        }
        
        for (int y = -90; y <= 90; y += GRID_SPACING) {
            Point screenPoint = coordinateConverter.convertToScreen(0, y);
            int adjustedY = screenPoint.y + MARGIN;
            g.drawLine(MARGIN, adjustedY, getWidth() - MARGIN, adjustedY);
            
            if (y != 0) {
                g.setColor(Color.DARK_GRAY);
                g.drawString(String.valueOf(y), MARGIN - 20, adjustedY + 5);
                g.setColor(GRID_COLOR);
            }
        }
    }

    private void drawAxes(Graphics g) {
        if (coordinateConverter == null) return;
        
        g.setColor(AXIS_COLOR);
        
        Point xAxisStart = coordinateConverter.convertToScreen(-90, 0);
        Point xAxisEnd = coordinateConverter.convertToScreen(90, 0);
        g.drawLine(MARGIN, xAxisStart.y + MARGIN, getWidth() - MARGIN, xAxisEnd.y + MARGIN);
        
        Point yAxisStart = coordinateConverter.convertToScreen(0, -90);
        Point yAxisEnd = coordinateConverter.convertToScreen(0, 90);
        g.drawLine(yAxisStart.x + MARGIN, MARGIN, yAxisEnd.x + MARGIN, getHeight() - MARGIN);
        
        Point origin = coordinateConverter.convertToScreen(0, 0);
        g.drawString("(0,0)", origin.x + MARGIN + 5, origin.y + MARGIN - 5);
        
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.drawString("X", getWidth() - MARGIN - 10, xAxisStart.y + MARGIN - 5);
        g.drawString("Y", yAxisStart.x + MARGIN + 5, MARGIN + 15);
    }

    private void drawAirport(Graphics g, Airport airport) {
        Point screenPos = coordinateConverter.convertToScreen(airport.getX(), airport.getY());
        int adjustedX = screenPos.x + MARGIN;
        int adjustedY = screenPos.y + MARGIN;
        
        Color fillColor;
        
        if (selectedAirport != null && selectedAirport.equals(airport)) {
            fillColor = blinkState ? SELECTED_COLOR : AIRPORT_COLOR;
        } else {
            fillColor = AIRPORT_COLOR;
        }
        
        g.setColor(fillColor);
        g.fillRect(adjustedX - airportSize/2, adjustedY - airportSize/2, airportSize, airportSize);
        
        g.setColor(TEXT_COLOR);
        g.drawString(airport.getCode(), adjustedX + airportSize/2 + 2, adjustedY);
    }
    
    private void drawAirplanes(Graphics g) {
        if (coordinateConverter == null || activeFlights == null) return;
        
        g.setColor(AIRPLANE_COLOR);
        for (ActiveFlight activeFlight : activeFlights) {
            if (activeFlight.isFlying() && !activeFlight.isFinished()) {
                Point pos = activeFlight.getCurrentPosition(coordinateConverter);
                if (pos != null) {
                    int adjustedX = pos.x + MARGIN;
                    int adjustedY = pos.y + MARGIN;
                    g.fillOval(adjustedX - AIRPLANE_SIZE/2, adjustedY - AIRPLANE_SIZE/2, 
                              AIRPLANE_SIZE, AIRPLANE_SIZE);
                }
            }
        }
    }
    
    public void setInactivityTimer(InactivityTimer inactivityTimer) {
        this.inactivityTimer = inactivityTimer;
    }
    
    public void stopBlinking() {
        if (blinkTimer != null) {
            blinkTimer.cancel();
        }
    }
    
    @Override
    public void removeNotify() {
        stopBlinking();
        super.removeNotify();
    }
}