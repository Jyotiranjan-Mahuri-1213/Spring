package com.demo.dependancy;

public class Address {
	String city;
	String Dist;
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getDist() {
		return Dist;
	}
	public void setDist(String dist) {
		Dist = dist;
	}
	@Override
	public String toString() {
		return "Address [city=" + city + ", Dist=" + Dist + "]";
	}
}
