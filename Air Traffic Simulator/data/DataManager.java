package data;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Vector;

import model.*;

public class DataManager 
{
	private Vector<Airport> airports;
	private Vector<Flight> flights;
	
	public DataManager() 
	{
		airports=new Vector<Airport>();
		flights=new Vector<Flight>();
	}
	
	public void addAirport(Airport airport)
	{
		for(Airport existingAirport : airports)
		{
			if(existingAirport.equals(airport))
			{
				throw new IllegalArgumentException("Airport code must be unique");
			}
		}
		airports.add(airport);
	}
	
	public void addFlight(Flight flight)
	{
		flights.add(flight);
	}

	public Vector<Airport> getAirports() {
        return new Vector<>(airports); 
    }
    
    public Vector<Flight> getFlights() {
        return new Vector<>(flights);
    }
	
    public void exportFlightsToCSV(String filename) throws IOException 
    {
        PrintWriter writer = null;
        try 
        {
            writer = new PrintWriter(new FileWriter(filename));
            writer.println("StartCode,EndCode,DepartureTime,Duration");
            
            for (Flight flight : flights) 
            {
                writer.println(flight.getStartAirport().getCode() + "," +flight.getEndAirport().getCode() + "," +flight.getDepartureTime() + "," +flight.getFlightDuration());
            }
        } 
        catch (IOException e) 
        {
            throw new IOException("Failed to create or write to file: " + filename + " - " + e.getMessage(), e);
        }
        finally 
        {
            if (writer != null) 
            {
                try 
                {
                    writer.close();
                } 
                catch (Exception e) 
                {
                    System.err.println("Warning: Failed to close file: " + e.getMessage());
                }
            }
        }
    }
    
    public void exportAirportsToCSV(String filename) throws IOException 
    {
        PrintWriter writer = null;
        try 
        {
            writer = new PrintWriter(new FileWriter(filename));
            writer.println("Name,Code,X,Y");
            
            for (Airport airport : airports) 
            {
                writer.println(airport.getName() + "," +airport.getCode() + "," +airport.getX() + "," +airport.getY());
            }
        }
        catch (IOException e) 
        {
            throw new IOException("Failed to create or write to file: " + filename + " - " + e.getMessage(), e);
        } 
        finally 
        {
            if (writer != null) 
            {
                try 
                {
                    writer.close();
                } 
                catch (Exception e) 
                {
                    System.err.println("Warning: Failed to close file: " + e.getMessage());
                }
            }
        }
    }
    
    public void importAirportsFromCSV(String filename) throws IOException {
        BufferedReader reader = null;
        try 
        {
            reader = new BufferedReader(new FileReader(filename));
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) 
            {
                if (isFirstLine) 
                {
                    isFirstLine = false;
                    continue; 
                }
                
                if (line.trim().isEmpty()) continue; 
                
                String[] parts = line.split(",");
                if (parts.length != 4) {
                    throw new IOException("Invalid format in line: " + line);
                }
                
                try {
                    String name = parts[0].trim();
                    String code = parts[1].trim();
                    double x = Double.parseDouble(parts[2].trim());
                    double y = Double.parseDouble(parts[3].trim());
                    
                    Airport airport = new Airport(name, code, x, y);
                    addAirport(airport);
                } catch (NumberFormatException e) {
                    throw new IOException("Invalid number format in line: " + line, e);
                } catch (IllegalArgumentException e) {
                    throw new IOException("Invalid data in line: " + line + " - " + e.getMessage(), e);
                }
            }
        } catch (FileNotFoundException e) {
            throw new IOException("File not found: " + filename, e);
        } catch (IOException e) {
            throw new IOException("Error reading file: " + filename + " - " + e.getMessage(), e);
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Warning: Failed to close file: " + e.getMessage());
                }
            }
        }
    }
    
    public void importFlightsFromCSV(String filename) throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(filename));
            String line;
            boolean isFirstLine = true;
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
            
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; 
                }
                
                if (line.trim().isEmpty()) continue; 
                
                String[] parts = line.split(",");
                if (parts.length != 4) {
                    throw new IOException("Invalid format in line: " + line);
                }
                
                try {
                    String startCode = parts[0].trim();
                    String endCode = parts[1].trim();
                    LocalTime departureTime = LocalTime.parse(parts[2].trim(), timeFormatter);
                    int duration = Integer.parseInt(parts[3].trim());
                    
                    Airport startAirport = findAirportByCode(startCode);
                    Airport endAirport = findAirportByCode(endCode);
                    
                    if (startAirport == null) {
                        throw new IOException("Unknown start airport code: " + startCode);
                    }
                    if (endAirport == null) {
                        throw new IOException("Unknown end airport code: " + endCode);
                    }
                    
                    Flight flight = new Flight(startAirport, endAirport, departureTime, duration);
                    addFlight(flight);
                } catch (DateTimeParseException e) {
                    throw new IOException("Invalid time format in line: " + line, e);
                } catch (NumberFormatException e) {
                    throw new IOException("Invalid number format in line: " + line, e);
                } catch (IllegalArgumentException e) {
                    throw new IOException("Invalid data in line: " + line + " - " + e.getMessage(), e);
                }
            }
        } catch (FileNotFoundException e) {
            throw new IOException("File not found: " + filename, e);
        } catch (IOException e) {
            throw new IOException("Error reading file: " + filename + " - " + e.getMessage(), e);
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Warning: Failed to close file: " + e.getMessage());
                }
            }
        }
    }

	public Airport findAirportByCode(String code) 
	{
		for(Airport airport : airports)
		{
			if(airport.getCode().equals(code))return airport;
		}
		return null;
	}

	public void clearData() {
		airports.clear();
		flights.clear();
	}
	public void clearAirports()
	{
		airports.clear();
	}
	public void clearFlights() {
		flights.clear();
	}

	public boolean validFlights() {
		for(Flight flight : flights)
		{
			String startCode=flight.getStartAirport().getCode();
			String endCode=flight.getEndAirport().getCode();
			Airport startAirport=findAirportByCode(startCode);
			Airport endAirport=findAirportByCode(endCode);
			if(startAirport==null || endAirport==null)return false;
		}
		return true;
	}
	
}
