package com.TrainTicket;

public class Train {
	private final int id;
	private final String name;
	private final String from;
	private final String to;
	private final int seatsAvailable;
	
	public Train(int id, String name,String from, String to, int seatsAvailable) {
		super();
		this.id = id;
		this.name=name;
		this.from = from;
		this.to = to;
		this.seatsAvailable = seatsAvailable;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getFrom() {
		return from;
	}

	public String getTo() {
		return to;
	}

	public int getSeatsAvailable() {
		return seatsAvailable;
	}

	 @Override
	    public String toString() {
	        return "[" + id + "] " + name + " : " + from + " -> " + to + " (Seats: " + seatsAvailable + ")";
	    }
	
	
	
	
	
	
	
	
	

}
