package util;

import java.awt.Point;

public class CoordinateConverter 
{
	private int panelWidth;
    private int panelHeight;
    private double scaleX;
    private double scaleY;
    private int offsetX;
    private int offsetY;
    
    public CoordinateConverter(int panelWidth,int panelHeight)
    {
    	this.panelWidth=panelWidth;
    	this.panelHeight=panelHeight;
    	calculateScalingFactors();
    }

	private void calculateScalingFactors() 
	{
        scaleX = panelWidth / 180.0;  
        scaleY = panelHeight / 180.0;
        offsetX = panelWidth / 2;
        offsetY = panelHeight / 2;
	}
	
	public Point convertToScreen(double logicalX, double logicalY) {
        int screenX = (int) (offsetX + (logicalX * scaleX));
        int screenY = (int) (offsetY - (logicalY * scaleY)); 
        return new Point(screenX, screenY);
    }

    public Point convertToLogical(int screenX, int screenY) {
        double logicalX = (screenX - offsetX) / scaleX;
        double logicalY = (offsetY - screenY) / scaleY; 
        return new Point((int) logicalX, (int) logicalY);
    }

    public void updatePanelSize(int width, int height) {
        this.panelWidth = width;
        this.panelHeight = height;
        calculateScalingFactors();
    }
    
    public int getPanelWidth() {
        return panelWidth;
    }

    public int getPanelHeight() {
        return panelHeight;
    }
}
