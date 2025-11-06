package model;

public class Airport {
	
	private String name;
	private String code;
	private double x;
	private double y;
	
	public Airport(String name, String code, double x, double y)
	{
			if(!validCode(code)) {throw new IllegalArgumentException("Invalid airport code");}
			if(!validCoordinate(x) || !validCoordinate(y)){throw new IllegalArgumentException("Coordinates must be between -90 and 90");}
			this.code=code;
			this.name=name;
			this.x=x;
			this.y=y;
	}
	
	private boolean validCode(String code) {
		if(code.length()!=3)return false;
		for(int i=0;i<code.length();i++)
		{
			char c=code.charAt(i);
			if(c<'A' || c>'Z')return false;
		}
		return true;
	}
	
	private boolean validCoordinate(double coordinate){
		return coordinate>=-90 && coordinate<=90;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
        if(!validCode(code)) {
            throw new IllegalArgumentException("Invalid airport code");
        }
        this.code = code;
    }

	public double getX() {
		return x;
	}

	public void setX(double x) {
        if(!validCoordinate(x)) {
            throw new IllegalArgumentException("X coordinate must be between -90 and 90");
        }
        this.x = x;
    }

	public double getY() {
		return y;
	}

	public void setY(double y) {
        if(!validCoordinate(y)) {
            throw new IllegalArgumentException("Y coordinate must be between -90 and 90");
        }
        this.y = y;
    }

	@Override
	public boolean equals(Object obj) {
		if (obj == null || getClass() != obj.getClass()) return false;
		Airport obja =(Airport) obj;
		return this.code.equals(obja.code);
	}
	
	
	
}
