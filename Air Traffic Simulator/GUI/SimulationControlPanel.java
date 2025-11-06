package GUI;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.LayoutManager;
import java.awt.Panel;
import java.awt.event.ActionListener;


public class SimulationControlPanel extends Panel {
	private Label timeLabel;
	private Button startButton;
	private Button pauseResumeButton;
	private Button resetButton;
	
	public SimulationControlPanel() {
		setLayout(new BorderLayout(5,5));
		add(createTimePanel(),BorderLayout.NORTH);
		add(createButtonPane(),BorderLayout.CENTER);
	}
	
	private Component createButtonPane() {
	    Panel buttonPanel = new Panel();
	    buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 100, 20));
	    
	    startButton = new Button("Start");
	    pauseResumeButton = new Button("Pause");
	    resetButton = new Button("Reset");
	    
	    Dimension buttonSize = new Dimension(80, 30);
	    startButton.setPreferredSize(buttonSize);
	    pauseResumeButton.setPreferredSize(buttonSize);
	    resetButton.setPreferredSize(buttonSize);
	    
	    pauseResumeButton.setEnabled(false);
	    resetButton.setEnabled(false);
	    
	    buttonPanel.add(startButton);
	    buttonPanel.add(pauseResumeButton);
	    buttonPanel.add(resetButton);
	    
	    return buttonPanel;
	}

	private Component createTimePanel() 
	{
		Panel timePanel=new Panel();
		timeLabel = new Label("Simulation Time: 00:00", Label.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        timePanel.add(timeLabel);
		timePanel.add(timeLabel);
		return timePanel;
	}

	public void addStartButtonListener(ActionListener listener)
	{
		startButton.addActionListener(listener);
	}
	
	public void addPauseResumeButtonListener(ActionListener listener)
	{
		pauseResumeButton.addActionListener(listener);
	}
	
	public void addResetButtonListener(ActionListener listener)
	{
		resetButton.addActionListener(listener);
	}
	

	public void updateTimeLabel(int totalMinutes) {
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;
        timeLabel.setText(String.format("Simulation Time: %02d:%02d", hours, minutes));
    }
	
	
	public void enableStartButton()
	{
		startButton.setEnabled(true);
	}
	public void disableStartButton()
	{
		startButton.setEnabled(false);
	}
	public void enableResetButton()
	{
		resetButton.setEnabled(true);
	}
	public void disableResetButton()
	{
		resetButton.setEnabled(false);
	}
	public void enablePauseResumeButton()
	{
		pauseResumeButton.setEnabled(true);
	}
	public void disablePauseResumeButton()
	{
		pauseResumeButton.setEnabled(false);
	}
	public void setPauseResumeButtonText(String text)
	{
		pauseResumeButton.setLabel(text);
	}
}
