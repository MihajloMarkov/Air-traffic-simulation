package util;

import java.awt.Button;
import java.awt.Dialog;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Timer;
import java.util.TimerTask;

public class InactivityTimer {
	private Timer timer;
    private long lastActivityTime;
    private final long inactivityTimeout = 60000; 
    private final long warningTime = 55000; 
    private Frame parentFrame;
    private Label countdownLabel;
    private Dialog warningDialog;
    private Boolean paused;
    private Boolean simualtionRunning;
    private Boolean airportSelected;
    
    public InactivityTimer(Frame parentFrame) {
    	paused=false;
    	simualtionRunning=false;
    	airportSelected=false;
        this.parentFrame = parentFrame;
        this.lastActivityTime = System.currentTimeMillis();
        startTimer();
        
        ActivityNotifier.setActivityCallback(() -> {
            userActivity();
        });
    }

    private void startTimer() {
        timer = new Timer(true); 
        
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                checkInactivity();
            }
        }, 1000, 1000); 
    }
    public void checkInactivity()
    {
    	if(paused)return;
    	long currtime=System.currentTimeMillis();
    	long inactiveTime=currtime-lastActivityTime;
    	long remainingTime = inactivityTimeout - inactiveTime;
    	int countdownValue = (int) Math.ceil(remainingTime / 1000.0);
    	if(inactiveTime >= inactivityTimeout) {
            EventQueue.invokeLater(() -> {
                parentFrame.dispose();
            });
        } else 
        	{
	        	if(inactiveTime >= warningTime && warningDialog==null) {
	        		
	            EventQueue.invokeLater(() -> {
	            	showWarningDialog(countdownValue);
	            });
	        	}
	            else {
	                EventQueue.invokeLater(() -> {
	                    updateCountdown(countdownValue);
	                });
				}
        	}
    }
	public void userActivity() {
		lastActivityTime=System.currentTimeMillis();
		EventQueue.invokeLater(() -> {
            if (warningDialog != null) {
               warningDialog.dispose();
               warningDialog=null;
            }
        });
	}
	
	private void showWarningDialog(int countdownValue) 
	{
		 	warningDialog = new Dialog(parentFrame, "Inactivity Warning", true);
	        warningDialog.setLayout(new FlowLayout());
	        warningDialog.setSize(400, 100);
	        warningDialog.setLocationRelativeTo(parentFrame);
	        
	        Button continueButton = new Button("Continue Working");
	        countdownLabel = new Label("Application will close in " + countdownValue + " seconds due to inactivity.");
	        continueButton.addActionListener(e -> {
	            userActivity();
	        });
	        warningDialog.addWindowListener(new WindowAdapter() {
	            @Override
	            public void windowClosing(WindowEvent e) {
	                userActivity();
	            }
	        });
	        warningDialog.add(countdownLabel);
	        warningDialog.add(continueButton);
	        warningDialog.setVisible(true);
	}
	private void updateCountdown(int countdownValue) {
        if (countdownLabel != null && countdownValue >= 0) {
            countdownLabel.setText("Application will close in " + countdownValue + " seconds due to inactivity.");
        }
    }
	public void stop() 
	{
        if (timer != null) {
            timer.cancel();
        }
        ActivityNotifier.setActivityCallback(null); 
    }
	
	private void pause() {
		paused = true;
	}

	private void resume() {
		if(!simualtionRunning && !airportSelected)
		{
		    paused = false;
		    lastActivityTime = System.currentTimeMillis(); 
		}
	}
	public void airportIsSelected()
	{
		airportSelected=true;
		pause();
	}
	public void simulationIsRunning()
	{
		simualtionRunning=true;
		pause();
	}
	public void simulationStopped()
	{
		simualtionRunning=false;
		resume();
	}
	public void airportUnselected()
	{
		airportSelected=false;
		resume();
	}
}
