package com.tka;

public class Student {
	   private int id;
	    private String name;
	    private String city;

	    // Getter and Setter

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getCity() {
	        return city;
	    }

	    public void setCity(String city) {
	        this.city = city;
	    }

	    // toString() method

	    @Override
	    public String toString() {
	        return "Student [id=" + id +
	               ", name=" + name +
	               ", city=" + city + "]";
	    }
	}


