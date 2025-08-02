package com.specbuilder5;



import com.fasterxml.jackson.annotation.JsonProperty;

public class Location {
	private double lat;
	private double lng;
	
	@JsonProperty("lng")
	public double getlan()
	{
		return lng;
	}
	@JsonProperty("lat")
	public double getlat()
	{
		return lat;
	}
	public void setlan(double lng)
	{
		this.lng=lng;
	}
	public void setlat(double lat)
	{
		this.lat=lat;
	}
}

